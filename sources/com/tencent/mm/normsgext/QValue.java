package com.tencent.mm.normsgext;

/* loaded from: classes11.dex */
public final class QValue<TValue> {
    private TValue value;

    public Object a() {
        return this.value;
    }

    public Object b(Object obj) {
        TValue tvalue = this.value;
        return tvalue != null ? tvalue : obj;
    }
}
