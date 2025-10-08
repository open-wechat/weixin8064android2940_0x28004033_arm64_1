package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes8.dex */
public class z9 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ Activity f79037a;

    /* renamed from: b */
    public final /* synthetic */ c0 f79038b;

    /* renamed from: c */
    public final /* synthetic */ int f79039c;

    /* renamed from: d */
    public final /* synthetic */ aa f79040d;

    public z9(aa aaVar, Activity activity, c0 c0Var, int i16) {
        this.f79040d = aaVar;
        this.f79037a = activity;
        this.f79038b = c0Var;
        this.f79039c = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        aa aaVar = this.f79040d;
        if (i16 != aaVar.f74288g) {
            return false;
        }
        int i18 = this.f79039c;
        c0 c0Var = this.f79038b;
        if (i17 == -1) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_mode", 1);
            oq4.l.j(this.f79037a, "wallet", ".balance.ui.lqt.WalletLqtPlanAddUI", intent2, null);
            c0Var.a(i18, aaVar.o("ok"));
        } else {
            c0Var.a(i18, aaVar.o("fail"));
            if (!mq4.x.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "openWCPayLQTDepositPlanAdd:fail");
            }
        }
        if (!mq4.x.c()) {
            mq4.x.f306284a = null;
        }
        return true;
    }
}
