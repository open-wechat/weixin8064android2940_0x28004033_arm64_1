package com.tencent.mm.plugin.webview.ui.tools;

import android.app.Dialog;
import android.view.ViewGroup;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class k3 extends a {

    /* renamed from: b */
    public final String f175535b;

    /* renamed from: c */
    public int f175536c;

    /* renamed from: d */
    public boolean f175537d;

    /* renamed from: e */
    public boolean f175538e;

    /* renamed from: f */
    public ViewGroup f175539f;

    /* renamed from: g */
    public Dialog f175540g;

    public k3(WebViewUI webViewUI) {
        super(webViewUI);
        this.f175535b = "MicroMsg.WalletWebViewHelper";
        this.f175537d = true;
    }

    public final void e(com.tencent.mm.sdk.platformtools.r4 mmkv) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(mmkv, "mmkv");
        mmkv.A("key_jsapi_pay_need_close", "");
        if (c().f173806x0 != null && (linkedList = c().f173806x0.f247427e) != null) {
            linkedList.clear();
        }
        c().finish();
    }

    public final boolean f(com.tencent.mm.sdk.platformtools.r4 r4Var) {
        if (r4Var == null) {
            r4Var = com.tencent.mm.sdk.platformtools.r4.G();
            kotlin.jvm.internal.o.f(r4Var, "getSingleDefault(...)");
        }
        String strT = r4Var.t("key_jsapi_pay_need_close", "");
        kotlin.jvm.internal.o.f(strT, "decodeString(...)");
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(strT) && kotlin.jvm.internal.o.b(strT, c().t7());
        com.tencent.mm.sdk.platformtools.m2.j(this.f175535b, "isSameUrl:" + z16 + ", pay need close url:%s rawUrl:%s", strT, c().t7());
        return z16;
    }

    public final void g(int i16) {
        ((pb0.t1) ((qb0.z) bv4.n0.c(qb0.z.class))).aa("7", "1", String.valueOf(i16), "");
    }
}
