package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.plugin.appbrand.jsapi.ef;
import com.tencent.mm.plugin.appbrand.jsapi.r1;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlinx.coroutines.p1;

/* loaded from: classes6.dex */
public class g implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public String f80989a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f80990b = "";

    /* renamed from: c, reason: collision with root package name */
    public h7 f80991c;

    public g(f fVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.r1
    public void a(String str) {
        m2.j("MicroMsg.MenuDelegate_CopyShortLink", "onReturnUrl %s", str);
        com.tencent.mm.plugin.appbrand.report.s0.e(this.f80989a, this.f80990b, 47, "", x8.i1(), str.isEmpty() ? 2 : 1, 0);
        ef.f76078a.c(com.tencent.mm.plugin.appbrand.jsapi.c1.f75640d, this);
        if (str.isEmpty()) {
            return;
        }
        h7 pageView = this.f80991c;
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), p1.f293216c, null, new ac1.j0(pageView, str, null), 2, null);
    }
}
