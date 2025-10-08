package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes8.dex */
public class x9 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ Activity f78995a;

    /* renamed from: b */
    public final /* synthetic */ c0 f78996b;

    /* renamed from: c */
    public final /* synthetic */ int f78997c;

    /* renamed from: d */
    public final /* synthetic */ y9 f78998d;

    public x9(y9 y9Var, Activity activity, c0 c0Var, int i16) {
        this.f78998d = y9Var;
        this.f78995a = activity;
        this.f78996b = c0Var;
        this.f78997c = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        y9 y9Var = this.f78998d;
        if (i16 != y9Var.f79013g) {
            return false;
        }
        int i18 = this.f78997c;
        c0 c0Var = this.f78996b;
        if (i17 == -1) {
            new Intent().putExtra("key_mode", 1);
            oq4.l.h(this.f78995a, "wallet", ".balance.ui.lqt.WalletLqtPlanBeforeHomeUI");
            c0Var.a(i18, y9Var.o("ok"));
        } else {
            c0Var.a(i18, y9Var.o("fail"));
            if (!mq4.x.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "openWCPayLQTDepositPlan:fail");
            }
        }
        if (!mq4.x.c()) {
            mq4.x.f306284a = null;
        }
        return true;
    }
}
