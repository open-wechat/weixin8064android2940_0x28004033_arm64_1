package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.plugin.appbrand.jsapi.ef;
import com.tencent.mm.plugin.appbrand.jsapi.r1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class d implements r1 {

    /* renamed from: a, reason: collision with root package name */
    public String f80924a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f80925b = "";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.r1
    public void a(String str) {
        m2.j("MicroMsg.MenuDelegate_CopyPath", "onReturnUrl %s", str);
        com.tencent.mm.plugin.appbrand.report.s0.e(this.f80924a, this.f80925b, 26, "", x8.i1(), str.isEmpty() ? 2 : 1, 0);
        ef.f76078a.c(com.tencent.mm.plugin.appbrand.jsapi.c1.f75641e, this);
    }
}
