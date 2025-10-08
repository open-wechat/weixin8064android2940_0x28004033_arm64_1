package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.pluginsdk.ui.tools.b9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class s0 implements b9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f128730a;

    public s0(n1 n1Var) {
        this.f128730a = n1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.WebViewLongClickHelper", "share image to friend fail, imgPath is null", null);
            return;
        }
        n1 n1Var = this.f128730a;
        if (n1Var.h()) {
            return;
        }
        try {
            n1Var.f().getInvoke().V8(str, ((com.tencent.mm.plugin.webview.core.q0) n1Var.f().getWebViewController()).V(), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewLongClickHelper", "sendImgToFriend fail, ex = " + e16.getMessage(), null);
        }
    }
}
