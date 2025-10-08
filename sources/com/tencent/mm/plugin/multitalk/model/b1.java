package com.tencent.mm.plugin.multitalk.model;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import k83.c4;
import k83.d4;

/* loaded from: classes13.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Notification f141082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f141083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f141084f;

    public b1(v0 v0Var, Notification notification, boolean z16) {
        this.f141084f = v0Var;
        this.f141082d = notification;
        this.f141083e = z16;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        v0 v0Var = this.f141084f;
        v0Var.f141367r1 = true;
        Intent intent = new Intent();
        if (v0Var.f141359n) {
            intent.putExtra("enterMainUIScreenProjectOnline", true);
            intent.putExtra("enterMainUIScreenProjectParams", v0Var.f141360o);
        }
        intent.setFlags(268435456);
        MultiTalkGroup multiTalkGroup = v0Var.f141370t;
        intent.putExtra("enterMainUiWxGroupId", multiTalkGroup != null ? multiTalkGroup.f67484f : "");
        intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, MultiTalkMainUI.class);
        intent.putExtra("notification", this.f141082d);
        intent.putExtra("enterMainUiSource", 1);
        d4 d4VarCa = e3.Ca();
        a1 a1Var = new a1(this);
        e3.sa().getClass();
        boolean z16 = e3.sa().f141364q.size() > e3.sa().f141364q.contains(nt0.w1.s());
        d4VarCa.getClass();
        d4VarCa.f287349f = intent;
        d4VarCa.f287348e = a1Var;
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            a1Var.d();
            d4VarCa.h(intent, z16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkSmallWindow", "mini, permission denied", null);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((g70.f) ((h70.i) bv4.n0.c(h70.i.class))).Fa(context, 9, context.getString(R.string.kbt), new c4(a1Var, d4VarCa, intent, z16), po4.a.a());
        }
    }
}
