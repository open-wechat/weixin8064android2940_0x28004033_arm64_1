package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class ee {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f73589d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f73590e;

    /* renamed from: a, reason: collision with root package name */
    public final ge.n f73591a;

    /* renamed from: b, reason: collision with root package name */
    public String f73592b;

    /* renamed from: c, reason: collision with root package name */
    public w0 f73593c;

    public ee(ge.n rt5) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f73591a = rt5;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeLaunchSessionPlugin", "didCreate appId:" + rt5.f70470m, null);
        this.f73592b = "";
        rt5.e1(new ae(this));
        de deVar = new de(this);
        String str = rt5.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        deVar.invoke(kVar);
        rt5.M.a(kVar);
        this.f73592b = "";
        this.f73593c = w0.HIDE;
    }

    public final int a() {
        int iD1 = (f73590e && this.f73593c == w0.LAUNCH_NATIVE_PAGE) ? x31.e.CTRL_INDEX : this.f73591a.D1();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeLaunchSessionPlugin", "sessionScene.get() return " + iD1 + ", kResetSceneAfterBackFromNativePage:" + f73590e, null);
        return iD1;
    }
}
