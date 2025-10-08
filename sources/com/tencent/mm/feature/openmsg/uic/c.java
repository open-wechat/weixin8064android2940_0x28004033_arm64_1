package com.tencent.mm.feature.openmsg.uic;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d f63379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(1);
        this.f63379d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v60.a state = (v60.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s60.c)) {
            i8 i8Var = ((s60.c) dVar).f352132b;
            d dVar2 = this.f63379d;
            if (i8Var == null) {
                m2.s("MicroMsg.OpenMsgPreProcessUIC", "msgInfo is null, return", null);
                dVar2.I3(null, null, null);
            } else {
                m4 m4Var = (m4) bv4.n0.c(m4.class);
                MaterialModel materialModelB = r60.g.f342738a.b(i8Var);
                if (materialModelB == null) {
                    dVar2.I3(null, i8Var, null);
                } else {
                    AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionSa = m4Var != null ? ((ra1.p) m4Var).sa(materialModelB) : null;
                    dVar2.I3(appBrandOpenMaterialCollectionSa, i8Var, materialModelB);
                    if (appBrandOpenMaterialCollectionSa != null && System.currentTimeMillis() - appBrandOpenMaterialCollectionSa.f81211h > ((Number) ((oh5.n) r60.d.f342733a).getValue()).longValue()) {
                        m2.j("MicroMsg.OpenMsgPreProcessUIC", "time:" + (System.currentTimeMillis() - appBrandOpenMaterialCollectionSa.f81211h) + " fetchOpenMaterialsByCgi", null);
                        ((ra1.p) m4Var).getClass();
                        sa1.p.f354237b.b(materialModelB, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
