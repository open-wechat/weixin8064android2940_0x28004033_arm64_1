package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.p7;
import nt0.y7;

/* loaded from: classes.dex */
public class h3 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f172295a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q5 f172296b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f172297c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f172298d;

    public h3(i3 i3Var, Context context, q5 q5Var, ProgressDialog progressDialog, Intent intent) {
        this.f172295a = context;
        this.f172296b = q5Var;
        this.f172297c = progressDialog;
        this.f172298d = intent;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        q5 q5Var = this.f172296b;
        Context context = this.f172295a;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiProfile", "getNow callback, msghandler has already been detached!", null);
            q5Var.a("fail", null);
            return;
        }
        ProgressDialog progressDialog = this.f172297c;
        if (progressDialog != null) {
            progressDialog.dismiss();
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
            com.tencent.mm.ipcinvoker.w0.c(true, new g3(this));
            q5Var.a("fail", null);
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        com.tencent.mm.modelavatar.g.f(str, 3);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.aa().j(str);
        Intent intent = this.f172298d;
        intent.addFlags(268435456);
        intent.putExtra("Contact_User", str);
        if (d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",42");
            intent.putExtra("Contact_Scene", 42);
        }
        ((p7) wi4.a.f392260a).i(intent, context);
        q5Var.a(null, null);
    }
}
