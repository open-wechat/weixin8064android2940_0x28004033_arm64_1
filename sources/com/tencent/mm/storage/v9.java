package com.tencent.mm.storage;

import gl.ya;

/* loaded from: classes7.dex */
public class v9 extends ya {

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f183847v = ya.initAutoDBInfo(v9.class);

    public v9(String str, String str2) {
        this();
        this.field_encryptUsername = str == null ? "" : str;
        this.field_conRemark = str2 == null ? "" : str2;
    }

    public void D0(String str) {
        this.field_conRemark = str;
    }

    public void E0(String str) {
        this.field_encryptUsername = str;
    }

    public Object clone() {
        return super.clone();
    }

    @Override // gl.ya, ht4.f0
    public ht4.e0 getDBInfo() {
        return f183847v;
    }

    public v9() {
        this.field_encryptUsername = "";
        this.field_conRemark = "";
    }
}
