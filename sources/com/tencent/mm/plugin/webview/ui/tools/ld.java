package com.tencent.mm.plugin.webview.ui.tools;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.Window;

/* loaded from: classes6.dex */
public final class ld {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.core.c3 f175609a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f175610b;

    public ld(com.tencent.mm.plugin.webview.core.c3 webViewController) {
        kotlin.jvm.internal.o.g(webViewController, "webViewController");
        this.f175609a = webViewController;
        int iD = ((ph5.b) jd.f174829h).d();
        byte[] bArr = new byte[iD];
        for (int i16 = 0; i16 < iD; i16++) {
            bArr[i16] = 0;
        }
        this.f175610b = bArr;
    }

    public final void a(tk4.f fVar) {
        Window window;
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.f175609a;
        Dialog dialog = c3Var.f171908o;
        if (dialog != null) {
            kotlin.jvm.internal.o.d(dialog);
            window = dialog.getWindow();
            if (window == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewWindowSecureHandler", "resetSecureFlagToWindow get null window from dialog:" + c3Var.f171908o, null);
            }
        } else {
            Activity activityA = mt4.a.a(fVar != null ? fVar.f365238d : null);
            if (activityA == null) {
                Context activityContextIfHas = c3Var.f171880a.getActivityContextIfHas();
                activityA = activityContextIfHas instanceof Activity ? (Activity) activityContextIfHas : null;
            }
            Window window2 = activityA != null ? activityA.getWindow() : null;
            if (window2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewWindowSecureHandler", "resetSecureFlagToWindow get null window from activity:" + activityA, null);
            }
            window = window2;
        }
        if (window == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.utils.s4.b(new kd(this, window));
    }

    public final void b(boolean z16, jd reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewWindowSecureHandler", "setVisualEffect hidden:" + z16 + ", reason:" + reason + ", webviewId:" + this.f175609a.V(), null);
        synchronized (this.f175610b) {
            this.f175610b[reason.ordinal()] = z16 ? (byte) 1 : (byte) 0;
        }
        a(this.f175609a.U0);
    }
}
