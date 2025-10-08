package com.tencent.youtu.sdkkitframework.framework;

import android.os.Process;
import android.text.TextUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class YtFSM {
    private static final String TAG = "YtFSM";
    private static YtFSM instance;
    private YtFSMBaseState currentState;
    private YtSDKKitFramework.IYtSDKKitFrameworkEventListener eventListener;
    private String firstStateName;
    private YtSDKKitFramework.YtSDKPlatformContext sdkPlatformContex;
    public String supportCodecJSONStr;
    private Thread updateEventHandler;
    private YtSDKKitFramework.YtSDKKitFrameworkWorkMode currentWorkMode = YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_UNKNOWN;
    private boolean isStarted = false;
    private boolean needEventHandler = false;
    private HashMap<String, YtFSMBaseState> stateMap = new HashMap<>();
    private YtFSMUpdateData currentData = new YtFSMUpdateData();
    private Lock stateLock = new ReentrantLock();
    private Lock startStopLock = new ReentrantLock();
    private ConcurrentLinkedQueue<YtFSMUpdateData> updateQueue = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<Object> eventQueue = new ConcurrentLinkedQueue<>();

    public class YtFSMFireEventData {
        YtSDKKitFramework.YtFrameworkFireEventType eventType;
        Object extraData;

        public YtFSMFireEventData(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
            this.eventType = ytFrameworkFireEventType;
            this.extraData = obj;
        }
    }

    public class YtFSMUpdateData {
        byte[] imageData;
        int imageHeight;
        int imageType;
        int imageWidth;
        long timeStamp;

        private YtFSMUpdateData() {
        }
    }

    private YtFSM() {
    }

    public static synchronized void clearInstance() {
        if (instance != null) {
            instance = null;
        }
    }

    public static synchronized YtFSM getInstance() {
        if (instance == null) {
            instance = new YtFSM();
        }
        return instance;
    }

    public void cleanUpQueue() {
        this.updateQueue.clear();
    }

    public YtSDKKitFramework.YtSDKPlatformContext getContext() {
        String str = TAG;
        YtLogger.i(str, "YtFSM#getContext");
        if (this.sdkPlatformContex == null) {
            YtLogger.i(str, "sdkPlatformContex == null");
            this.sdkPlatformContex = new YtSDKKitFramework.YtSDKPlatformContext();
        }
        return this.sdkPlatformContex;
    }

    public YtFSMBaseState getStateByName(String str) {
        if (this.stateMap.containsKey(str)) {
            return this.stateMap.get(str);
        }
        return null;
    }

    public YtSDKKitFramework.YtSDKKitFrameworkWorkMode getWorkMode() {
        return this.currentWorkMode;
    }

    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        try {
            this.eventQueue.add(new YtFSMFireEventData(ytFrameworkFireEventType, obj));
        } catch (Exception e16) {
            YtLogger.e(TAG, "Handle event failed:" + e16.getLocalizedMessage());
        }
    }

    public void handlePauseEvent() {
        Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    public void handleResumeEvent() {
        Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    public int registerState(YtFSMBaseState ytFSMBaseState) {
        YtSDKStats.getInstance().registerStateName(ytFSMBaseState.getStateSimpleName());
        this.stateMap.put(ytFSMBaseState.getStateName(), ytFSMBaseState);
        return 0;
    }

    public void reset() {
        YtLogger.i(TAG, "FSM reset work mode " + this.currentWorkMode);
        this.supportCodecJSONStr = null;
        try {
            this.eventQueue.add("reset");
        } catch (Exception e16) {
            YtLogger.e(TAG, "handle reset failed:" + e16.getLocalizedMessage());
        }
    }

    public void sendFSMEvent(HashMap<String, Object> map) {
        if (this.eventListener == null) {
            YtLogger.e(TAG, "Event listener not init");
            return;
        }
        if (map.containsKey(StateEvent.Name.PROCESS_RESULT)) {
            YtLogger.i(TAG, "send framework event result: " + map.get(StateEvent.Name.PROCESS_RESULT) + " errorcode:" + map.get(StateEvent.Name.ERROR_CODE));
        }
        this.eventListener.onFrameworkEvent(map);
    }

    public void sendNetworkRequest(String str, String str2, String str3, HashMap<String, String> map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) {
        if (!TextUtils.isEmpty(this.supportCodecJSONStr)) {
            sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.framework.YtFSM.2
                {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(StateEvent.Name.MESSAGE, YtFSM.this.supportCodecJSONStr);
                        jSONObject.put(StateEvent.Name.ERROR_CODE, ErrorCode.YT_SDK_ACTION_VIDEO_CONSERVATION_SUCCESS);
                    } catch (JSONException unused) {
                    }
                    put(StateEvent.Name.CONSERVATION_VIDEO_MESSAGE, jSONObject.toString());
                }
            });
        }
        if (this.eventListener == null) {
            YtLogger.e(TAG, "Event listener not init");
        } else {
            sendFSMEvent(new HashMap<String, Object>(str) { // from class: com.tencent.youtu.sdkkitframework.framework.YtFSM.3
                final /* synthetic */ String val$netType;

                {
                    this.val$netType = str;
                    put(StateEvent.Name.UI_TIPS, str);
                }
            });
            this.eventListener.onNetworkRequestEvent(str2, str3, map, iYtSDKKitNetResponseParser);
        }
    }

    public void setContext(YtSDKKitFramework.YtSDKPlatformContext ytSDKPlatformContext) {
        this.sdkPlatformContex = ytSDKPlatformContext;
    }

    public void setEventListener(YtSDKKitFramework.IYtSDKKitFrameworkEventListener iYtSDKKitFrameworkEventListener) {
        this.eventListener = iYtSDKKitFrameworkEventListener;
    }

    public void start(String str, YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode, final int i16) {
        String str2 = TAG;
        YtLogger.i(str2, "FSM start use work mode " + ytSDKKitFrameworkWorkMode);
        try {
            try {
                this.startStopLock.lock();
                if (!this.isStarted) {
                    this.firstStateName = str;
                    this.currentWorkMode = ytSDKKitFrameworkWorkMode;
                    this.isStarted = true;
                    this.needEventHandler = true;
                    if (this.stateMap.containsKey(str)) {
                        YtLogger.i(str2, "start set current state:" + str);
                        YtFSMBaseState ytFSMBaseState = this.stateMap.get(this.firstStateName);
                        this.currentState = ytFSMBaseState;
                        ytFSMBaseState.enter();
                    } else {
                        YtLogger.e(str2, "Start " + str + " failed which is not found");
                    }
                    this.updateQueue.clear();
                    Thread thread = new Thread(new Runnable() { // from class: com.tencent.youtu.sdkkitframework.framework.YtFSM.1
                        @Override // java.lang.Runnable
                        public void run() throws InterruptedException, SecurityException, IllegalArgumentException {
                            Process.setThreadPriority(i16);
                            while (YtFSM.this.needEventHandler) {
                                if (YtFSM.this.isStarted) {
                                    while (!YtFSM.this.eventQueue.isEmpty()) {
                                        Object objPoll = YtFSM.this.eventQueue.poll();
                                        if (objPoll instanceof String) {
                                            if (((String) objPoll).equals("reset")) {
                                                Iterator it = YtFSM.this.stateMap.values().iterator();
                                                while (it.hasNext()) {
                                                    ((YtFSMBaseState) it.next()).reset();
                                                }
                                                if (YtFSM.this.stateMap.containsKey(YtFSM.this.firstStateName)) {
                                                    YtLogger.i(YtFSM.TAG, "reset set current state:" + YtFSM.this.firstStateName);
                                                    YtFSM ytFSM = YtFSM.this;
                                                    ytFSM.currentState = (YtFSMBaseState) ytFSM.stateMap.get(YtFSM.this.firstStateName);
                                                    YtFSM.this.currentState.enter();
                                                } else {
                                                    YtLogger.e(YtFSM.TAG, "reset failed: " + YtFSM.this.firstStateName + " state is not found");
                                                }
                                                YtFSM.this.updateQueue.clear();
                                            }
                                        } else if (objPoll instanceof YtFSMFireEventData) {
                                            YtFSMFireEventData ytFSMFireEventData = (YtFSMFireEventData) objPoll;
                                            YtLogger.i(YtFSM.TAG, "handleevent " + ytFSMFireEventData.eventType + " for all states");
                                            Iterator it5 = YtFSM.this.stateMap.values().iterator();
                                            while (it5.hasNext()) {
                                                ((YtFSMBaseState) it5.next()).handleEvent(ytFSMFireEventData.eventType, ytFSMFireEventData.extraData);
                                            }
                                        }
                                    }
                                    try {
                                        YtFSM.this.stateLock.lock();
                                        YtFSMUpdateData ytFSMUpdateData = (YtFSMUpdateData) YtFSM.this.updateQueue.poll();
                                        if (ytFSMUpdateData != null) {
                                            YtFSM.this.currentData = ytFSMUpdateData;
                                            if (YtFSM.this.currentState != null) {
                                                YtFSM.this.currentState.update(YtFSM.this.currentData.imageData, YtFSM.this.currentData.imageWidth, YtFSM.this.currentData.imageHeight, YtFSM.this.currentData.imageType, YtFSM.this.currentData.timeStamp);
                                            }
                                        }
                                    } finally {
                                        YtFSM.this.stateLock.unlock();
                                    }
                                }
                                try {
                                    Thread.sleep(5L);
                                } catch (InterruptedException unused) {
                                    YtLogger.e(YtFSM.TAG, "sleep failed");
                                }
                            }
                        }
                    });
                    this.updateEventHandler = thread;
                    thread.setName("YtEventUpdateThread");
                    this.updateEventHandler.start();
                }
            } catch (Exception e16) {
                YtLogger.e(TAG, e16.getLocalizedMessage());
            }
        } finally {
            this.startStopLock.unlock();
        }
    }

    public void stop() {
        YtLogger.i(TAG, "FSM stop work mode " + this.currentWorkMode);
        try {
            try {
                this.startStopLock.lock();
                this.needEventHandler = false;
                Thread thread = this.updateEventHandler;
                if (thread != null && thread.isAlive()) {
                    this.updateEventHandler.join();
                }
                if (this.isStarted) {
                    this.isStarted = false;
                    Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
                    while (it.hasNext()) {
                        it.next().unload();
                    }
                    this.stateMap.clear();
                    this.updateQueue.clear();
                }
            } catch (InterruptedException e16) {
                YtLogger.e(TAG, e16.getLocalizedMessage());
            }
        } finally {
            this.startStopLock.unlock();
        }
    }

    public int transitNextRound(String str) {
        if (!this.stateMap.containsKey(str)) {
            YtLogger.e(TAG, "transitnextround faild:" + str + " state is not found");
            return -1;
        }
        this.currentState.exit();
        YtLogger.i(TAG, "transitnextround set current state:" + str);
        YtFSMBaseState ytFSMBaseState = this.stateMap.get(str);
        this.currentState = ytFSMBaseState;
        ytFSMBaseState.enter();
        return 0;
    }

    public int transitNow(String str) {
        if (!this.stateMap.containsKey(str)) {
            YtLogger.e(TAG, "transitnow failed:" + str + " state is not found");
            return -1;
        }
        this.currentState.exit();
        YtLogger.i(TAG, "transitnow set current state:" + str);
        YtFSMBaseState ytFSMBaseState = this.stateMap.get(str);
        this.currentState = ytFSMBaseState;
        ytFSMBaseState.enter();
        YtFSMUpdateData ytFSMUpdateData = this.currentData;
        if (ytFSMUpdateData != null) {
            this.currentState.update(ytFSMUpdateData.imageData, ytFSMUpdateData.imageWidth, ytFSMUpdateData.imageHeight, ytFSMUpdateData.imageType, ytFSMUpdateData.timeStamp);
        }
        return 0;
    }

    public void update(byte[] bArr, int i16, int i17, int i18, long j16) {
        if (this.isStarted) {
            if (bArr == null) {
                YtLogger.w(TAG, "imageData == null");
                return;
            }
            if (bArr.length == 0) {
                YtLogger.w(TAG, "imageData.length == 0");
                return;
            }
            if (!this.updateQueue.isEmpty()) {
                this.updateQueue.clear();
            }
            YtFSMUpdateData ytFSMUpdateData = new YtFSMUpdateData();
            ytFSMUpdateData.imageData = (byte[]) bArr.clone();
            ytFSMUpdateData.imageWidth = i16;
            ytFSMUpdateData.imageHeight = i17;
            ytFSMUpdateData.imageType = i18;
            ytFSMUpdateData.timeStamp = j16;
            this.updateQueue.add(ytFSMUpdateData);
        }
    }

    public void updateSDKSetting(JSONObject jSONObject) {
        Iterator<YtFSMBaseState> it = this.stateMap.values().iterator();
        while (it.hasNext()) {
            it.next().updateSDKSetting(jSONObject);
        }
    }
}
