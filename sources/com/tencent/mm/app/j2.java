package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class j2 implements l2 {

    /* renamed from: d */
    public final /* synthetic */ k2 f50871d;

    public j2(k2 k2Var) {
        this.f50871d = k2Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        k2 k2Var = this.f50871d;
        if (k2Var.getHandler() != null) {
            k2Var.getHandler().post(new i2(this, str));
        } else {
            k2Var.onAppBackground(str);
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        k2 k2Var = this.f50871d;
        if (k2Var.getHandler() != null) {
            k2Var.getHandler().post(new h2(this, str));
        } else {
            k2Var.onAppForeground(str);
        }
    }
}
