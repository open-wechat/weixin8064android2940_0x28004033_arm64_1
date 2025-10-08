package com.tencent.kinda.framework.app;

/* loaded from: classes10.dex */
public class TestMeasure {
    public static final String TAG = "TestMeasure";
    public long valMeasure = 0;
    public long valLayout = 0;

    public void reset() {
        this.valMeasure = 0L;
        this.valLayout = 0L;
    }

    public String result() {
        return String.format("result valMeasure:%s valLayout:%s total:%s", Long.valueOf(this.valMeasure), Long.valueOf(this.valLayout), Long.valueOf(this.valLayout + this.valMeasure));
    }
}
