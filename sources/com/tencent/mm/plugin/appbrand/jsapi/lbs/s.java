package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public class s implements e1 {

    /* renamed from: a */
    public final /* synthetic */ g1 f76674a;

    /* renamed from: b */
    public final /* synthetic */ t8 f76675b;

    public s(u uVar, g1 g1Var, t8 t8Var) {
        this.f76674a = g1Var;
        this.f76675b = t8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0037  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r6) {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.jsapi.lbs.g1 r0 = r5.f76674a
            com.tencent.mm.plugin.appbrand.jsapi.lbs.y0 r0 = r0.f76640v
            int r1 = r6.hashCode()
            r2 = -1562453447(0xffffffffa2deda39, float:-6.0404273E-18)
            r3 = 1
            if (r1 == r2) goto L2d
            r2 = -1514425717(0xffffffffa5bbb28b, float:-3.2560314E-16)
            if (r1 == r2) goto L23
            r2 = 1073716042(0x3fff9b4a, float:1.9969265)
            if (r1 == r2) goto L19
            goto L37
        L19:
            java.lang.String r1 = "StateListening"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L37
            r6 = 0
            goto L38
        L23:
            java.lang.String r1 = "StateSuspend"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L37
            r6 = 2
            goto L38
        L2d:
            java.lang.String r1 = "StateNotListening"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L37
            r6 = r3
            goto L38
        L37:
            r6 = -1
        L38:
            com.tencent.mm.plugin.appbrand.t8 r1 = r5.f76675b
            r2 = 0
            java.lang.String r4 = "MicroMsg.AppBrand.JsApiEnableLocationUpdateWxa"
            if (r6 == 0) goto L51
            if (r6 == r3) goto L42
            goto L5f
        L42:
            java.lang.String r6 = "STATE_NOT_LISTENING, stop blink"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r2)
            if (r0 == 0) goto L5f
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r6 = r1.getRuntime()
            r0.b(r6)
            goto L5f
        L51:
            java.lang.String r6 = "STATE_LISTENING, start blink"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r2)
            if (r0 == 0) goto L5f
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r6 = r1.getRuntime()
            r0.a(r6)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.lbs.s.a(java.lang.String):void");
    }
}
