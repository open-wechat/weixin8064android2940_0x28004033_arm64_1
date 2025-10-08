package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes6.dex */
public final class r7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ di5.a f77199d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(di5.a aVar) {
        super(0);
        this.f77199d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) this.f77199d.invoke();
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaAudioFocusComponent", "runtimeProvider, hostComponent is null", null);
            return null;
        }
        com.tencent.mm.plugin.appbrand.page.p5 p5VarL0 = lVar instanceof com.tencent.mm.plugin.appbrand.page.p5 ? (com.tencent.mm.plugin.appbrand.page.p5) lVar : lVar instanceof t8 ? ((t8) lVar).l0() : null;
        if (p5VarL0 != null) {
            return p5VarL0.getRuntime();
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaAudioFocusComponent", "runtimeProvider, pageView is null", null);
        return null;
    }
}
