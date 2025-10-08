package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class j1 implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f175077a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175078b;

    public j1(y0 y0Var, Intent intent) {
        this.f175078b = y0Var;
        this.f175077a = intent;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        com.tencent.mm.plugin.webview.stub.z0 z0Var;
        y0 y0Var = this.f175078b;
        y0Var.f175449s = null;
        if (y0Var.f175432d == null || (z0Var = y0Var.f175455x) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "getNow callback, msghandler has already been detached!", null);
            y0Var.j5(y0Var.f175433e, "profile:fail", null);
            return;
        }
        try {
            z0Var.f1(199, null);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "hide dialog fail %s", e16.getMessage());
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().g0(str);
        }
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            z16 = false;
        } else {
            str = d3VarN.h1();
        }
        if (!z16) {
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, js4.m.a(y0Var.f175432d).getString(R.string.fds, 3, -1), 0).show();
            y0Var.j5(y0Var.f175433e, "profile:fail", null);
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        com.tencent.mm.modelavatar.g.f(str, 3);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.aa().j(str);
        Intent intent = this.f175077a;
        intent.addFlags(268435456);
        intent.putExtra("Contact_User", str);
        if (d3VarN.o2()) {
            Bundle bundle = y0Var.f175440n;
            int i16 = bundle != null ? bundle.getInt("Contact_Scene", 42) : 42;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + "," + i16);
            intent.putExtra("Contact_Scene", i16);
        }
        y0Var.h7(intent);
        y0Var.j5(y0Var.f175433e, "profile:ok", null);
    }
}
