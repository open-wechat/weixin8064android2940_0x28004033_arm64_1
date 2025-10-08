package com.tencent.thumbplayer.core.connection;

import java.util.HashMap;

/* loaded from: classes14.dex */
public class TPNativePlayerConnectionNode {
    private HashMap<Integer, HashMap<Integer, Long>> mLongMap;

    public TPNativePlayerConnectionNode() {
        this.mLongMap = null;
        this.mLongMap = new HashMap<>();
    }

    public boolean addAction(int i16) {
        if (this.mLongMap.containsKey(Integer.valueOf(i16))) {
            return false;
        }
        this.mLongMap.put(Integer.valueOf(i16), new HashMap<>());
        return true;
    }

    public void removeAction(int i16) {
        if (this.mLongMap.containsKey(Integer.valueOf(i16))) {
            this.mLongMap.remove(Integer.valueOf(i16));
        }
    }

    public boolean setLongActionConfig(int i16, int i17, long j16) {
        if (!this.mLongMap.containsKey(Integer.valueOf(i16))) {
            return false;
        }
        this.mLongMap.get(Integer.valueOf(i16)).put(Integer.valueOf(i17), Long.valueOf(j16));
        return true;
    }
}
