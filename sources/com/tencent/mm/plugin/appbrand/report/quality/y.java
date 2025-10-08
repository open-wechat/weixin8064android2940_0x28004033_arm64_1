package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.autogen.mmdata.rpt.WeAppNewGameQualityRuntimeStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class y {
    public final void a(QualitySessionRuntime qualitySessionRuntime, Map sceneMap) {
        fd.a0 a0Var;
        Iterator it;
        QualitySessionRuntime session = qualitySessionRuntime;
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(sceneMap, "sceneMap");
        if (sceneMap.isEmpty()) {
            m2.e("MicroMsg.GameMultiSceneReport", "session or sceneMap null ", null);
            return;
        }
        fd.a0 a0VarH = fd.b0.INST.h();
        int iW = (int) x8.w(a3.f181960a);
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        wg.c cVarC = tVar.c();
        boolean zD = cVarC.d();
        cVarC.f();
        String strB = n2.b(a3.f181960a);
        Iterator it5 = sceneMap.entrySet().iterator();
        int i16 = 0;
        int i17 = 0;
        while (it5.hasNext()) {
            Map.Entry entry = (Map.Entry) it5.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            int i18 = 5;
            if (i17 >= 5) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String extraInfo = ((r1) obj).f83256z;
                kotlin.jvm.internal.o.f(extraInfo, "extraInfo");
                Object arrayList = linkedHashMap.get(extraInfo);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(extraInfo, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                List list2 = (List) entry2.getValue();
                if (i17 >= i18) {
                    break;
                }
                r1 r1Var = new r1();
                r1Var.B = iIntValue;
                r1Var.f83255y = strB;
                r1Var.f83233c = ((r1) list2.get(i16)).f83233c;
                r1Var.f83254x = ((r1) list2.get(i16)).f83254x;
                r1Var.f83253w = ((r1) list2.get(i16)).f83253w;
                r1Var.f83256z = ((r1) list2.get(i16)).f83256z;
                r1Var.A = ((r1) list2.get(i16)).A;
                Iterator it6 = list2.iterator();
                int i19 = i16;
                while (it6.hasNext()) {
                    i19 += ((r1) it6.next()).f83231a;
                }
                r1Var.f83231a = i19 / list2.size();
                Iterator it7 = list2.iterator();
                int i26 = i16;
                while (it7.hasNext()) {
                    i26 += ((r1) it7.next()).f83245o;
                }
                r1Var.f83245o = i26 / list2.size();
                Iterator it8 = list2.iterator();
                int i27 = i16;
                while (it8.hasNext()) {
                    i27 += ((r1) it8.next()).f83250t;
                }
                r1Var.f83250t = i27;
                Iterator it9 = list2.iterator();
                int i28 = i16;
                while (it9.hasNext()) {
                    i28 += ((r1) it9.next()).f83251u;
                }
                r1Var.f83251u = i28;
                Iterator it10 = list2.iterator();
                int i29 = i16;
                while (it10.hasNext()) {
                    i29 += ((r1) it10.next()).f83252v;
                }
                r1Var.f83252v = i29 / list2.size();
                int i36 = a0VarH.f227805a;
                r1Var.f83239i = i36;
                r1Var.f83240j = i36 - session.f83060x;
                r1Var.C = iW;
                r1Var.D = a0VarH.f227808d;
                Iterator it11 = list2.iterator();
                int i37 = i16;
                while (it11.hasNext()) {
                    i37 += ((r1) it11.next()).E;
                }
                r1Var.E = i37 / list2.size();
                Iterator it12 = list2.iterator();
                int i38 = i16;
                while (it12.hasNext()) {
                    i38 += ((r1) it12.next()).G;
                }
                r1Var.G = i38 / list2.size();
                Iterator it13 = list2.iterator();
                int i39 = i16;
                while (it13.hasNext()) {
                    i39 += ((r1) it13.next()).E;
                }
                r1Var.F = i39 / list2.size();
                r1Var.H = cVarC.b();
                r1Var.I = (zD ? 1 : 0) | 0;
                r1Var.f83241k = ((r1) list2.get(list2.size() - 1)).f83241k;
                list2.size();
                r1Var.toString();
                h hVar = c.f83077a;
                QualitySessionRuntime qualitySessionRuntimeB = c.b(session.f83043e, true);
                if (qualitySessionRuntimeB == null) {
                    a0Var = a0VarH;
                    it = it5;
                } else {
                    WeAppNewGameQualityRuntimeStruct weAppNewGameQualityRuntimeStruct = new WeAppNewGameQualityRuntimeStruct();
                    weAppNewGameQualityRuntimeStruct.f59383d = weAppNewGameQualityRuntimeStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
                    weAppNewGameQualityRuntimeStruct.f59384e = qualitySessionRuntimeB.f83047i;
                    int i46 = qualitySessionRuntimeB.f83044f;
                    weAppNewGameQualityRuntimeStruct.f59385f = i46 != 1 ? i46 != 2 ? i46 != 3 ? null : fl.i.demo : fl.i.debug : fl.i.release;
                    weAppNewGameQualityRuntimeStruct.f59386g = weAppNewGameQualityRuntimeStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
                    a0Var = a0VarH;
                    weAppNewGameQualityRuntimeStruct.f59387h = qualitySessionRuntimeB.f83045g;
                    weAppNewGameQualityRuntimeStruct.f59388i = weAppNewGameQualityRuntimeStruct.b("NetworkType", r1Var.f83255y, true);
                    weAppNewGameQualityRuntimeStruct.f59389j = qualitySessionRuntimeB.f83046h;
                    ICommLibReader iCommLibReaderL2 = qualitySessionRuntimeB.f83052p.l2(false);
                    weAppNewGameQualityRuntimeStruct.f59390k = weAppNewGameQualityRuntimeStruct.b("LibVersion", iCommLibReaderL2 == null ? "" : iCommLibReaderL2.Z0(), true);
                    it = it5;
                    weAppNewGameQualityRuntimeStruct.f59391l = r1Var.f83253w;
                    if (r1Var.f83233c != null) {
                        weAppNewGameQualityRuntimeStruct.f59392m = r0.ordinal();
                    } else {
                        weAppNewGameQualityRuntimeStruct.f59392m = 0L;
                    }
                    weAppNewGameQualityRuntimeStruct.f59393n = r1Var.B;
                    weAppNewGameQualityRuntimeStruct.f59394o = r1Var.f83241k / 1000;
                    weAppNewGameQualityRuntimeStruct.f59395p = r1Var.f83231a;
                    weAppNewGameQualityRuntimeStruct.f59396q = r1Var.f83245o;
                    weAppNewGameQualityRuntimeStruct.f59397r = r1Var.f83250t;
                    weAppNewGameQualityRuntimeStruct.f59398s = r1Var.f83251u;
                    weAppNewGameQualityRuntimeStruct.f59399t = r1Var.f83252v;
                    weAppNewGameQualityRuntimeStruct.f59400u = r1Var.f83239i;
                    weAppNewGameQualityRuntimeStruct.f59401v = r1Var.f83240j;
                    weAppNewGameQualityRuntimeStruct.f59402w = r1Var.C;
                    weAppNewGameQualityRuntimeStruct.f59403x = r1Var.D;
                    weAppNewGameQualityRuntimeStruct.f59404y = r1Var.E;
                    weAppNewGameQualityRuntimeStruct.f59405z = r1Var.G;
                    weAppNewGameQualityRuntimeStruct.A = r1Var.F;
                    weAppNewGameQualityRuntimeStruct.B = r1Var.H;
                    weAppNewGameQualityRuntimeStruct.C = r1Var.I;
                    weAppNewGameQualityRuntimeStruct.D = weAppNewGameQualityRuntimeStruct.b("ExtraInfo", r1Var.f83256z, true);
                    weAppNewGameQualityRuntimeStruct.F = weAppNewGameQualityRuntimeStruct.b("RuntimePlatformInfo", r1Var.A, true);
                    weAppNewGameQualityRuntimeStruct.n();
                    weAppNewGameQualityRuntimeStruct.k();
                }
                i17++;
                session = qualitySessionRuntime;
                it5 = it;
                a0VarH = a0Var;
                i16 = 0;
                i18 = 5;
            }
            session = qualitySessionRuntime;
            it5 = it5;
            a0VarH = a0VarH;
            i16 = 0;
        }
    }
}
