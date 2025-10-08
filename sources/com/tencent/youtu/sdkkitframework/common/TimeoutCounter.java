package com.tencent.youtu.sdkkitframework.common;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class TimeoutCounter {
    private static final String TAG = "TimeoutCounter";
    private String name;
    private long elaspeTimeMs = 0;
    private long targetTimeoutMs = 0;
    private boolean needTimer = false;
    private boolean needShowTimer = true;

    public TimeoutCounter(String str) {
        this.name = str;
    }

    public void cancel() {
        YtLogger.i(TAG, this.name + " cancel");
        this.needTimer = false;
    }

    public boolean checkTimeout() {
        return this.needTimer && this.targetTimeoutMs > 0 && System.currentTimeMillis() - this.elaspeTimeMs > this.targetTimeoutMs;
    }

    public void init(long j16, boolean z16) {
        this.targetTimeoutMs = j16;
        this.needShowTimer = z16;
        YtLogger.i(TAG, this.name + " init with " + this.targetTimeoutMs);
    }

    public boolean isRunning() {
        return this.needTimer && this.targetTimeoutMs > 0;
    }

    public void reset() {
        YtLogger.i(TAG, this.name + " reset");
        this.needTimer = true;
        if (this.targetTimeoutMs > 0 && this.needShowTimer) {
            YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>() { // from class: com.tencent.youtu.sdkkitframework.common.TimeoutCounter.1
                {
                    put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.TIMEOUT_COUNTDOWN_BEGIN);
                    put(StateEvent.Name.COUNTDOWN_TIME, Long.valueOf(TimeoutCounter.this.targetTimeoutMs));
                }
            });
        }
        this.elaspeTimeMs = System.currentTimeMillis();
    }

    public void start() {
        reset();
    }
}
