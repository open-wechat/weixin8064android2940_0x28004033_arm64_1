package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class u0 {

    /* renamed from: b */
    public static MMWebView f173299b;

    /* renamed from: a */
    public static final u0 f173298a = new u0();

    /* renamed from: c */
    public static final oh5.g f173300c = oh5.h.a(q0.f173282d);

    /* renamed from: d */
    public static final oh5.g f173301d = oh5.h.a(r0.f173290d);

    public final void a() {
        if (((Boolean) ((oh5.n) f173301d).getValue()).booleanValue() && ((Boolean) ((oh5.n) f173300c).getValue()).booleanValue()) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.WebViewPreloadRenderProcessHelper", "preload", null);
            ah0.v.V(new t0(jCurrentTimeMillis));
        }
    }
}
