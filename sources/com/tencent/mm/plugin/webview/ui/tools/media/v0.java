package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes3.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v0 f175767a = new v0();

    public final void a(Context ui6, rn0.g1 mpShareVideoInfo, int i16) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(mpShareVideoInfo, "mpShareVideoInfo");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i17 = 2;
        Object[] objArr = new Object[2];
        if (i16 == 1) {
            i17 = 10;
        } else if (i16 != 3) {
            i17 = 6;
        }
        objArr[0] = Integer.valueOf(i17);
        objArr[1] = 3;
        g0Var.c(18589, objArr);
        if (!(ui6 instanceof WebViewUI)) {
            m2.e("MicroMsg.JsApiHandleMPPageAction", "not in WebViewUI now!", null);
            return;
        }
        i1 i1Var = new i1(ui6, 1, false);
        i1Var.f198461i = new s0(ui6, i16);
        i1Var.f198469q = new t0(ui6, mpShareVideoInfo, i16);
        i1Var.A = new u0(i16);
        i1Var.q(" ", 1, 0);
        i1Var.O1 = true;
        i1Var.u();
    }
}
