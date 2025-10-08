package com.tencent.mm.feature.openmsg.uic;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f63377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f63377d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v60.a state = (v60.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s60.d)) {
            ArrayList arrayList = ((s60.d) dVar).f352133b;
            b bVar = this.f63377d;
            if (arrayList == null || arrayList.size() <= 0) {
                m2.s("MicroMsg.OpenMsgAppBrandMultiSelectPreProcessUIC", "msgInfo is null, return", null);
                bVar.I3(null, null);
            } else {
                m4 m4Var = (m4) bv4.n0.c(m4.class);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MaterialModel materialModelB = r60.g.f342738a.b((i8) it.next());
                    if (materialModelB != null) {
                        arrayList2.add(materialModelB);
                    } else {
                        arrayList2.add(new MaterialModel("unsupported", "", ""));
                    }
                }
                AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionGa = m4Var != null ? ((ra1.p) m4Var).ga(arrayList2) : null;
                bVar.I3(appBrandOpenMaterialCollectionGa, arrayList);
                long jCurrentTimeMillis = System.currentTimeMillis();
                kotlin.jvm.internal.o.d(appBrandOpenMaterialCollectionGa);
                if (jCurrentTimeMillis - appBrandOpenMaterialCollectionGa.f81211h > ((Number) ((oh5.n) r60.d.f342735c).getValue()).longValue()) {
                    m2.j("MicroMsg.OpenMsgAppBrandMultiSelectPreProcessUIC", "time:" + (System.currentTimeMillis() - appBrandOpenMaterialCollectionGa.f81211h) + " fetchMultiSelectOpenMaterialsByCgi", null);
                    ((ra1.p) m4Var).fa(arrayList2, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
