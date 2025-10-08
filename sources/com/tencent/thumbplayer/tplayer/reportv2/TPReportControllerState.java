package com.tencent.thumbplayer.tplayer.reportv2;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class TPReportControllerState {
    public static final int IDLE = 1;
    private static final int INDEX = 0;
    public static final int PREPARED = 3;
    public static final int PREPARING = 2;
    private static final Map<Integer, String> STATE_TO_STRING_MAP;
    private int mCurState = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface STATE {
    }

    static {
        HashMap map = new HashMap();
        STATE_TO_STRING_MAP = map;
        map.put(1, "IDLE");
        map.put(2, "PREPARING");
        map.put(3, "PREPARED");
    }

    public synchronized int getState() {
        return this.mCurState;
    }

    public synchronized boolean isMatchState(int i16) {
        return this.mCurState == i16;
    }

    public synchronized void setState(int i16) {
        this.mCurState = i16;
    }

    public synchronized String toString() {
        return "state[ cur : " + STATE_TO_STRING_MAP.get(Integer.valueOf(this.mCurState)) + " ]";
    }
}
