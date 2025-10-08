package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes.dex */
public class ba implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ int f75365a;

    /* renamed from: b */
    public final /* synthetic */ int f75366b;

    /* renamed from: c */
    public final /* synthetic */ Activity f75367c;

    /* renamed from: d */
    public final /* synthetic */ c0 f75368d;

    /* renamed from: e */
    public final /* synthetic */ int f75369e;

    /* renamed from: f */
    public final /* synthetic */ da f75370f;

    public ba(da daVar, int i16, int i17, Activity activity, c0 c0Var, int i18) {
        this.f75370f = daVar;
        this.f75365a = i16;
        this.f75366b = i17;
        this.f75367c = activity;
        this.f75368d = c0Var;
        this.f75369e = i18;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        da daVar = this.f75370f;
        if (i16 != daVar.f76022h) {
            return false;
        }
        int i18 = this.f75369e;
        c0 c0Var = this.f75368d;
        if (i17 == -1) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_account_type", 1);
            int i19 = this.f75365a;
            Activity activity = this.f75367c;
            if (i19 == 1) {
                intent2.putExtra("show_open_toast", this.f75366b);
                oq4.l.j(activity, "wallet", ".balance.ui.lqt.WalletLqtBalanceAutoTransferUI", intent2, null);
            } else {
                if (!((IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(com.tencent.mm.sdk.platformtools.z9.f182649a, new Bundle(), ca.class)).f64400d) {
                    oq4.l.j(activity, "wallet", ".balance.ui.lqt.WalletLqtDetailUI", intent2, null);
                }
            }
            c0Var.a(i18, daVar.o("ok"));
        } else {
            c0Var.a(i18, daVar.o("fail"));
            if (!mq4.x.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "JsApiOpenWCPayLQTDetail:fail");
            }
        }
        if (!mq4.x.c()) {
            mq4.x.f306284a = null;
        }
        return true;
    }
}
