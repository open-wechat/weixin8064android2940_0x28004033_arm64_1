package com.tencent.mm.plugin.appbrand.report;

import wq4.gj3;

/* loaded from: classes8.dex */
public class e implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ cd.c f82754d;

    /* renamed from: e */
    public final /* synthetic */ f f82755e;

    public e(f fVar, cd.c cVar) {
        this.f82755e = fVar;
        this.f82754d = cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.plugin.appbrand.networking.p pVar = (com.tencent.mm.plugin.appbrand.networking.p) obj2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameExtraConfigMgr", "hy: on get wxa game config resp: success?:%s, exception?:%s", bool, pVar);
        boolean zBooleanValue = bool.booleanValue();
        f fVar = this.f82755e;
        if (zBooleanValue) {
            gj3 gj3Var = this.f82754d.f22928b;
            if (gj3Var == null) {
                kotlin.jvm.internal.o.o("response");
                throw null;
            }
            i iVar = fVar.f82766f;
            iVar.f82786c = gj3Var.f399968d;
            iVar.f82787d = gj3Var.f399969e;
            iVar.f82788e = gj3Var.f399970f;
            iVar.f82789f = gj3Var.f399971g;
            iVar.f82790g = gj3Var.f399972h;
        }
        h hVar = fVar.f82765e;
        if (hVar != null) {
            ((b31.f) hVar).a(bool.booleanValue(), pVar);
        }
        return oh5.f0.f319900a;
    }
}
