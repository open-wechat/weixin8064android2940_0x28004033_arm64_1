package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f170545d;

    public q(l lVar) {
        this.f170545d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f170545d;
        Dialog dialog = lVar.f170356i;
        if (dialog != null && dialog.isShowing()) {
            lVar.f170356i.dismiss();
            lVar.f170356i = null;
        }
        if (lVar.f170352e.u2()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "!contact.isContact() close page", null);
        String strH1 = lVar.f170352e.h1();
        nt0.g9.h(strH1, new p(this, strH1));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(strH1, 15);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().k(strH1);
        ((xt.i) ((yt.q2) bv4.n0.c(yt.q2.class))).getClass();
        bu0.x2.Na().x0(strH1);
        ((xt.i) ((yt.q2) bv4.n0.c(yt.q2.class))).getClass();
        bu0.x2.Ra().O0(strH1);
        ((xt.i) ((yt.q2) bv4.n0.c(yt.q2.class))).getClass();
        bu0.x2.Sa().O0(strH1);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.ui.LauncherUI"));
        intent.addFlags(67108864);
        Activity activity = (Activity) lVar.f170351d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayHKNotify$4", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayHKNotify$4", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
