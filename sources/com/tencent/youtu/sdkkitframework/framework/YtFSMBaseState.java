package com.tencent.youtu.sdkkitframework.framework;

import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class YtFSMBaseState {
    private static final String TAG = "YtFSMBaseState";
    protected boolean isFirstEnter = true;
    private long printFrameLogTime;
    protected HashMap<String, Object> stateData;
    protected String stateName;
    protected String stateSimpleName;

    public boolean containsKey(String str) {
        return this.stateData.containsKey(str);
    }

    public void enter() {
        YtSDKStats.getInstance().enterState(this.stateSimpleName);
        if (this.isFirstEnter) {
            this.isFirstEnter = false;
            enterFirst();
        }
        YtLogger.i(TAG, this.stateName + " enter");
    }

    public abstract void enterFirst();

    public void exit() {
        YtLogger.i(TAG, this.stateName + " exit");
    }

    public Object getStateDataBy(String str) {
        return this.stateData.get(str);
    }

    public String getStateName() {
        return this.stateName;
    }

    public String getStateSimpleName() {
        return this.stateSimpleName;
    }

    public void handleEvent(YtSDKKitFramework.YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
    }

    public void handleStateAction(String str, Object obj) {
    }

    public void loadStateWith(String str, JSONObject jSONObject) {
        this.stateName = str;
        try {
            this.stateSimpleName = Class.forName(str).getSimpleName();
        } catch (Exception unused) {
            this.stateSimpleName = str.split("\\.")[r2.length - 1];
        }
        YtLogger.i(TAG, "load " + this.stateSimpleName);
        this.stateData = new HashMap<>();
        YtSDKStats.getInstance().registerStateName(this.stateSimpleName);
    }

    public void moveToNextState() {
        YtLogger.i(TAG, this.stateName + " move to next");
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void reset() {
        this.isFirstEnter = true;
        this.stateData.clear();
        YtLogger.i(TAG, this.stateName + " reset");
    }

    public void unload() {
        YtLogger.i(TAG, "unload " + this.stateSimpleName);
        this.stateData.clear();
    }

    public void update(byte[] bArr, int i16, int i17, int i18, long j16) {
        YtSDKStats.getInstance().updateState(this.stateName);
        if (System.currentTimeMillis() - this.printFrameLogTime > 3000) {
            this.printFrameLogTime = System.currentTimeMillis();
            YtLogger.d(TAG, this.stateName + " update bgr image width:" + i16 + ",height:" + i17);
        }
        YtLogger.i(TAG, this.stateName + " update image : " + i16 + "x" + i17 + " type " + i18);
    }

    public void updateDataBy(String str, Object obj) {
        this.stateData.put(str, obj);
    }

    public void updateSDKSetting(JSONObject jSONObject) {
    }
}
