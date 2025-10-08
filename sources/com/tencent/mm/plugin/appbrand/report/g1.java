package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.autogen.mmdata.rpt.WeAppVideoCastStruct;
import com.tencent.mm.plugin.appbrand.app.h9;

@cv4.b
/* loaded from: classes8.dex */
public final class g1 extends bv4.w implements u81.g {

    /* renamed from: d, reason: collision with root package name */
    public boolean f82777d;

    /* renamed from: e, reason: collision with root package name */
    public String f82778e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f82779f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f82780g = "";

    public static final WeAppVideoCastStruct aa(g1 g1Var, int i16) {
        g1Var.getClass();
        WeAppVideoCastStruct weAppVideoCastStruct = new WeAppVideoCastStruct();
        weAppVideoCastStruct.f59970d = weAppVideoCastStruct.b("AppId", g1Var.f82779f, true);
        if (h9.Pa().v1(weAppVideoCastStruct.f59970d, "appInfo") != null) {
            weAppVideoCastStruct.f59971e = r1.D0().f258291d + 1000;
        }
        weAppVideoCastStruct.f59975i = i16;
        weAppVideoCastStruct.f59972f = System.currentTimeMillis();
        weAppVideoCastStruct.f59974h = weAppVideoCastStruct.b("VideoUrl", g1Var.f82778e, true);
        weAppVideoCastStruct.f59973g = weAppVideoCastStruct.b("PagePath", g1Var.f82780g, true);
        weAppVideoCastStruct.f59981o = g1Var.f82777d ? 2L : 1L;
        return weAppVideoCastStruct;
    }

    public void da(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new c1(this, i16));
    }

    public void fa(boolean z16, String deviceName, String manufactureName, int i16) {
        kotlin.jvm.internal.o.g(deviceName, "deviceName");
        kotlin.jvm.internal.o.g(manufactureName, "manufactureName");
        ((rd5.t0) rd5.t0.f344539d).g(new e1(this, i16, z16, deviceName, manufactureName));
    }
}
