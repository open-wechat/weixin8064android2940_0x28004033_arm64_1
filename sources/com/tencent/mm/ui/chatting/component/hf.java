package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.ui.chatting.ChattingFooterMoreBtnBar;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class hf extends a implements ym.e {

    /* renamed from: f */
    public static final ff f187505f = new ff(null);

    /* renamed from: e */
    public ChattingFooterMoreBtnBar f187506e;

    @Override // ym.d
    public void R(long j16, String str) {
        boolean zContains = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).U.contains(new g73.a(j16, str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgComponent", "onEditModeItemClick msgId:" + j16 + " isSelected:" + zContains, null);
        t60.k kVar = (t60.k) bv4.n0.c(t60.k.class);
        String strV = this.f186947d.v();
        u60.n nVar = (u60.n) kVar;
        if (!nVar.isEnable()) {
            t60.j jVar = nVar.f370212e;
            if (jVar != null) {
                ((gf) jVar).a(false);
                return;
            }
            return;
        }
        HashMap map = nVar.f370211d;
        if (!zContains) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgService", "updateMsgMultiSelect remove msgId:" + j16, null);
            map.remove(Long.valueOf(j16));
            return;
        }
        if (map.containsKey(Long.valueOf(j16))) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenMsgService", "updateMsgMultiSelect warning, msgId:" + j16, null);
            return;
        }
        com.tencent.mm.storage.i8 i8VarN = sn0.g0.U0.n(strV, j16);
        MaterialModel materialModelB = r60.g.f342738a.b(i8VarN);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgService", "updateMsgMultiSelect msgId:" + j16 + " msgInfo:" + i8VarN + " materialModel:" + materialModelB, null);
        if (materialModelB != null) {
            map.put(Long.valueOf(j16), materialModelB);
            com.tencent.mm.plugin.appbrand.service.m4 m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class);
            Collection collectionValues = map.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            List listQ0 = ph5.n0.Q0(collectionValues);
            ra1.p pVar = (ra1.p) m4Var;
            pVar.getClass();
            String strA = listQ0.isEmpty() ? "" : sa1.b.f354216a.a(listQ0);
            ConcurrentHashMap concurrentHashMap = nVar.f370213f;
            if (concurrentHashMap.containsKey(strA)) {
                Object obj = concurrentHashMap.get(strA);
                kotlin.jvm.internal.o.d(obj);
                if (((Boolean) obj).booleanValue()) {
                    t60.j jVar2 = nVar.f370212e;
                    if (jVar2 != null) {
                        ((gf) jVar2).a(true);
                        return;
                    }
                    return;
                }
                t60.j jVar3 = nVar.f370212e;
                if (jVar3 != null) {
                    ((gf) jVar3).a(false);
                    return;
                }
                return;
            }
            Collection collectionValues2 = map.values();
            kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
            AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionGa = pVar.ga(ph5.n0.Q0(collectionValues2));
            if (appBrandOpenMaterialCollectionGa == null || System.currentTimeMillis() - appBrandOpenMaterialCollectionGa.f81211h > ((Number) ((oh5.n) r60.d.f342734b).getValue()).longValue()) {
                Collection collectionValues3 = map.values();
                kotlin.jvm.internal.o.f(collectionValues3, "<get-values>(...)");
                pVar.fa(ph5.n0.Q0(collectionValues3), new u60.m(nVar, strA));
            }
            if (appBrandOpenMaterialCollectionGa != null) {
                if (appBrandOpenMaterialCollectionGa.f81210g.size() > 0) {
                    t60.j jVar4 = nVar.f370212e;
                    if (jVar4 != null) {
                        ((gf) jVar4).a(true);
                        return;
                    }
                    return;
                }
                t60.j jVar5 = nVar.f370212e;
                if (jVar5 != null) {
                    ((gf) jVar5).a(false);
                }
            }
        }
    }

    @Override // ym.d
    public void S() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgComponent", "onEnterEditMode", null);
        t60.k kVar = (t60.k) bv4.n0.c(t60.k.class);
        gf gfVar = new gf(this);
        u60.n nVar = (u60.n) kVar;
        nVar.getClass();
        if (nVar.isEnable()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgService", "enableMultiSelect callback:" + gfVar, null);
            nVar.f370211d.clear();
            nVar.f370212e = gfVar;
        }
    }

    @Override // ym.d
    public void U() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgComponent", "onExitLongClickMode", null);
        u60.n nVar = (u60.n) ((t60.k) bv4.n0.c(t60.k.class));
        nVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenMsgService", "disableMultiSelect", null);
        nVar.f370211d.clear();
        nVar.f370212e = null;
        nVar.f370213f.clear();
    }
}
