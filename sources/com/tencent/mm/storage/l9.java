package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class l9 extends gl.v9 implements s4 {

    /* renamed from: z, reason: collision with root package name */
    public static final ht4.e0 f183612z = new ht4.e0();

    /* renamed from: y, reason: collision with root package name */
    public d8 f183613y;

    public l9() {
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        String str;
        l9 l9Var = (l9) obj;
        d8 d8Var = this.f183613y;
        if (d8Var != null) {
            return d8Var.U(l9Var != null ? l9Var.f183613y : null);
        }
        return l9Var != null && this.field_msgId == l9Var.field_msgId && this.field_foldCount == l9Var.field_foldCount && this.field_showStatus == l9Var.field_showStatus && (((str = this.field_title) != null && str.equals(l9Var.field_title)) || (this.field_title == null && l9Var.field_title == null));
    }

    @Override // gl.v9, ht4.f0
    public ht4.e0 getDBInfo() {
        return f183612z;
    }

    public l9(long j16) {
        this.field_msgId = j16;
    }
}
