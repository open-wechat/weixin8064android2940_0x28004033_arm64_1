package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes.dex */
public class ea implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ Activity f76043a;

    /* renamed from: b */
    public final /* synthetic */ c0 f76044b;

    /* renamed from: c */
    public final /* synthetic */ int f76045c;

    /* renamed from: d */
    public final /* synthetic */ fa f76046d;

    public ea(fa faVar, Activity activity, c0 c0Var, int i16) {
        this.f76046d = faVar;
        this.f76043a = activity;
        this.f76044b = c0Var;
        this.f76045c = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        fa faVar = this.f76046d;
        int iHashCode = faVar.hashCode() & 65535;
        int i18 = this.f76045c;
        c0 c0Var = this.f76044b;
        if (i16 != iHashCode) {
            if (i16 == (faVar.hashCode() & 65534)) {
                return false;
            }
            if (i17 == -1) {
                c0Var.a(i18, faVar.o("ok"));
            } else {
                c0Var.a(i18, faVar.o("fail"));
            }
            return true;
        }
        if (i17 == -1) {
            oq4.l.n(this.f76043a, "wallet", ".balance.ui.lqt.WalletLqtBeforeSaveUI", new Intent(), faVar.hashCode() & 65534);
            c0Var.a(i18, faVar.o("ok"));
        } else {
            c0Var.a(i18, faVar.o("fail"));
            if (!mq4.x.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "JsApiOpenWCPayLQTSave:fail");
            }
        }
        if (!mq4.x.c()) {
            mq4.x.f306284a = null;
        }
        return true;
    }
}
