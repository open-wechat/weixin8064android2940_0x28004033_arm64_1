package com.tencent.youtu.sdkkitframework.common;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class YtSDKStats extends YtFSMBaseState {
    private static YtSDKStats ytSDKStats;
    private String currentAction;
    private long currentEnterTimeStampMS;
    private String currentState;
    private String preInfo;
    private String preUpdateState;
    private HashMap<String, Object> stateNameMap = new HashMap<>();

    public static synchronized void clearInstance() {
        if (ytSDKStats != null) {
            ytSDKStats = null;
        }
    }

    public static synchronized YtSDKStats getInstance() {
        YtSDKStats ytSDKStats2 = ytSDKStats;
        if (ytSDKStats2 != null) {
            return ytSDKStats2;
        }
        YtSDKStats ytSDKStats3 = new YtSDKStats();
        ytSDKStats = ytSDKStats3;
        return ytSDKStats3;
    }

    public static String getNowTimeStamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    private void makeReport(String str, String str2, HashMap<String, Object> map, String str3, String str4) {
        HashMap<String, Object> map2 = new HashMap<>();
        HashMap map3 = new HashMap();
        map3.put("state_id", str);
        map3.put("state_action", str2);
        if (map != null) {
            map3.put("state_error", map);
        }
        if (str3 != null) {
            map3.put("state_cost", str3);
        }
        if (str4 != null) {
            map3.put("state_info", str4);
        }
        map2.put(StateEvent.Name.STATE_STATS, map3);
        sendStateEvent(map2);
    }

    private void sendStateEvent(HashMap<String, Object> map) {
        if (map != null) {
            YtFSM.getInstance().sendFSMEvent(map);
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
    }

    public void enterState(String str) {
        Object obj = this.stateNameMap.get(str);
        if (obj == null) {
            return;
        }
        this.currentAction = "enter";
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            exitState();
            if (this.currentAction != null) {
                this.currentEnterTimeStampMS = System.currentTimeMillis();
                this.currentState = str;
                makeReport(str, this.currentAction, null, null, null);
            }
        }
        this.stateNameMap.put(str, Integer.valueOf(iIntValue + 1));
    }

    public void exitState() {
        if (this.currentState != null) {
            makeReport(this.currentState, "exit", null, Long.toString(System.currentTimeMillis() - this.currentEnterTimeStampMS), null);
        }
    }

    public void registerStateName(String str) {
        this.stateNameMap.put(str, 0);
    }

    public void reportError(int i16, String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(StateEvent.Name.ERROR_CODE, Integer.valueOf(i16));
        map.put("error_msg", str);
        makeReport(this.currentState, this.currentAction, map, null, null);
    }

    public void reportInfo(String str) {
        String str2 = this.preInfo;
        if (str2 == null || !str2.equals(str)) {
            this.preInfo = str;
        }
        makeReport(this.currentState, this.currentAction, null, null, str);
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        Iterator<String> it = this.stateNameMap.keySet().iterator();
        while (it.hasNext()) {
            this.stateNameMap.put(it.next(), 0);
        }
        this.currentState = null;
        this.preUpdateState = null;
        this.preInfo = null;
    }

    public void updateState(String str) {
        this.currentAction = "update";
        String str2 = this.preUpdateState;
        if (str2 == null || !str2.equals(this.currentState)) {
            String str3 = this.currentState;
            this.preUpdateState = str3;
            makeReport(str3, this.currentAction, null, null, null);
        }
    }
}
