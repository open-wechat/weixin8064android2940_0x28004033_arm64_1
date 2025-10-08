package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public class k9 implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f70815d;

    public k9(l9 l9Var, int i16) {
        this.f70815d = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String appId = (String) obj;
        Integer num = (Integer) obj2;
        kotlin.jvm.internal.o.g(appId, "appId");
        if (((l44.a0) bv4.n0.c(l44.a0.class)).Id(1, "weapp_".concat(appId))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "onTeenModeDataChanged not kill authed %s", appId);
            return Boolean.FALSE;
        }
        if (this.f70815d != 0 || !((com.tencent.mm.plugin.appbrand.appusage.y5) bv4.n0.c(com.tencent.mm.plugin.appbrand.appusage.y5.class)).N1(appId, num.intValue())) {
            return Boolean.TRUE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "onTeenModeDataChanged not kill collection %s", appId);
        return Boolean.FALSE;
    }
}
