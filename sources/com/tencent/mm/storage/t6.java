package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class t6 extends gl.b3 {
    public static final ht4.e0 H = gl.b3.initAutoDBInfo(t6.class);

    public boolean D0() {
        return this.field_isSend % 2 == 0;
    }

    @Override // gl.b3, ht4.f0
    public ht4.e0 getDBInfo() {
        return H;
    }
}
