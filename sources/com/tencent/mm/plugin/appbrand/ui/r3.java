package com.tencent.mm.plugin.appbrand.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class r3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public static final r3 f84751d = new r3();

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (i16 == 0) {
            com.tencent.mm.plugin.appbrand.utils.q3 q3Var = com.tencent.mm.plugin.appbrand.utils.q3.f85279a;
            ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.q3.f85280b).getValue()).putInt("MicroMsg.LuggageTraceBooter", -1);
            return;
        }
        if (i16 == 1) {
            com.tencent.mm.plugin.appbrand.utils.q3 q3Var2 = com.tencent.mm.plugin.appbrand.utils.q3.f85279a;
            ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.q3.f85280b).getValue()).putInt("MicroMsg.LuggageTraceBooter", 0);
            com.tencent.mm.plugin.appbrand.service.b0.f83465a.c(false);
            com.tencent.luggage.sdk.jsapi.component.service.g2.f28937a.a(com.tencent.luggage.sdk.jsapi.component.service.y1.f29065a);
            return;
        }
        if (i16 == 2) {
            com.tencent.mm.plugin.appbrand.utils.q3 q3Var3 = com.tencent.mm.plugin.appbrand.utils.q3.f85279a;
            ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.q3.f85280b).getValue()).putInt("MicroMsg.LuggageTraceBooter", 1);
            com.tencent.mm.plugin.appbrand.service.b0.f83465a.c(false);
            com.tencent.luggage.sdk.jsapi.component.service.g2.f28937a.a(com.tencent.luggage.sdk.jsapi.component.service.y1.f29065a);
            return;
        }
        if (i16 != 3) {
            return;
        }
        com.tencent.mm.plugin.appbrand.utils.q3 q3Var4 = com.tencent.mm.plugin.appbrand.utils.q3.f85279a;
        ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.q3.f85280b).getValue()).putInt("MicroMsg.LuggageTraceBooter", 3);
        com.tencent.mm.plugin.appbrand.service.b0.f83465a.c(false);
        com.tencent.luggage.sdk.jsapi.component.service.g2.f28937a.a(com.tencent.luggage.sdk.jsapi.component.service.y1.f29065a);
    }
}
