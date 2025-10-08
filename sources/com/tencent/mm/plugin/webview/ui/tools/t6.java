package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class t6 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a6 f176718a;

    public t6(a6 a6Var) {
        this.f176718a = a6Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "do del cancel", null);
            return;
        }
        Bundle bundle = new Bundle();
        a6 a6Var = this.f176718a;
        bundle.putLong("fav_local_id", a6Var.b().getLongExtra("fav_local_id", -1L));
        try {
            if (!a6Var.c().C1.A.Qd(bundle)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "try to del web url fail", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "del fav web url ok, finish webview ui", null);
            com.tencent.mm.plugin.webview.model.w5 w5Var = a6Var.c().f173752d2;
            Boolean bool = Boolean.TRUE;
            com.tencent.mm.plugin.webview.model.k5 k5Var = w5Var.f173115j;
            if (k5Var != null) {
                try {
                    k5Var.a("mm_del_fav", bool);
                } catch (Exception unused) {
                }
            }
            a6Var.c().finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewMenuHelper", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "try to del web url crash", null);
        }
    }
}
