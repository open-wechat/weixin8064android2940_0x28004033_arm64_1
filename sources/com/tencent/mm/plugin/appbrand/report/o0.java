package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.autogen.mmdata.rpt.WeAppVideoCastStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes8.dex */
public final class o0 implements bf.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f83030d = new n0(null);

    /* renamed from: a, reason: collision with root package name */
    public final bf.f f83031a;

    /* renamed from: b, reason: collision with root package name */
    public final long f83032b;

    /* renamed from: c, reason: collision with root package name */
    public final String f83033c;

    public o0(bf.f castContext) {
        g3 g3VarD0;
        p5 pageView;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        kotlin.jvm.internal.o.g(castContext, "castContext");
        this.f83031a = castContext;
        AppBrandRuntime appBrandRuntime = ((bf.o1) castContext).f14958g;
        String strE1 = null;
        k6 k6Var = appBrandRuntime instanceof k6 ? (k6) appBrandRuntime : null;
        this.f83032b = (k6Var == null || (appBrandInitConfigWCA0 = k6Var.a0()) == null) ? 0L : appBrandInitConfigWCA0.f28816z + 1000;
        AppBrandRuntime appBrandRuntime2 = ((bf.o1) castContext).f14958g;
        if (appBrandRuntime2 != null && (g3VarD0 = appBrandRuntime2.d0()) != null && (pageView = g3VarD0.getPageView()) != null) {
            strE1 = pageView.e1();
        }
        this.f83033c = strE1 == null ? "" : strE1;
    }

    @Override // bf.l
    public void b(bf.a action, int i16, String manufactureName, String deviceName, boolean z16) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(manufactureName, "manufactureName");
        kotlin.jvm.internal.o.g(deviceName, "deviceName");
        WeAppVideoCastStruct weAppVideoCastStruct = new WeAppVideoCastStruct();
        AppBrandRuntime appBrandRuntime = ((bf.o1) this.f83031a).f14958g;
        weAppVideoCastStruct.f59970d = weAppVideoCastStruct.b("AppId", appBrandRuntime != null ? appBrandRuntime.f70470m : null, true);
        weAppVideoCastStruct.f59971e = this.f83032b;
        weAppVideoCastStruct.f59972f = System.currentTimeMillis();
        weAppVideoCastStruct.f59973g = weAppVideoCastStruct.b("PagePath", this.f83033c, true);
        weAppVideoCastStruct.f59974h = weAppVideoCastStruct.b("VideoUrl", com.tencent.mm.plugin.appbrand.utils.i1.a(((bf.o1) this.f83031a).f14959h), true);
        weAppVideoCastStruct.f59975i = action.f14849d;
        weAppVideoCastStruct.f59976j = i16;
        weAppVideoCastStruct.f59977k = z16 ? 1L : 0L;
        weAppVideoCastStruct.f59979m = weAppVideoCastStruct.b("ModelName", deviceName, true);
        weAppVideoCastStruct.f59980n = weAppVideoCastStruct.b("ManuFacturer", manufactureName, true);
        bf.o1 o1Var = (bf.o1) this.f83031a;
        weAppVideoCastStruct.f59981o = o1Var.f14961m ? 2L : 1L;
        weAppVideoCastStruct.f59982p = bf.d2.f14899d != o1Var.f14957f ? 1L : 0L;
        weAppVideoCastStruct.k();
    }
}
