package uk2;

import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import md2.j4;
import md2.k4;
import qb2.ge;
import wq4.ao1;
import wq4.v62;
import wq4.w62;
import zd2.c6;

/* loaded from: classes3.dex */
public final class e2 {

    /* renamed from: b */
    public static boolean f373656b;

    /* renamed from: c */
    public static boolean f373657c;

    /* renamed from: d */
    public static boolean f373658d;

    /* renamed from: a */
    public static final e2 f373655a = new e2();

    /* renamed from: e */
    public static final oh5.g f373659e = oh5.h.a(c2.f373628d);

    public static void d(e2 e2Var, tb2.e eVar, j11.w0 bundle, boolean z16, int i16, Object obj) {
        e2Var.getClass();
        kotlin.jvm.internal.o.g(bundle, "bundle");
        if (x8.K0(bundle.f275952b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[tryToPreRender] fail, appId is empty!", null);
            return;
        }
        boolean zAa = ((oc) ((b5) bv4.n0.c(b5.class))).aa(bundle.f275952b, j4.f304079a.x());
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[tryToPreRender] hasInstance:" + zAa + ",appId:" + bundle.f275952b + ",patch:" + bundle.f275960f, null);
        if (zAa) {
            return;
        }
        e2Var.b(eVar, bundle);
    }

    public final void a(tb2.e eVar) {
        LinkedList<v62> list;
        ao1 ao1Var;
        k4 k4Var = k4.f304092a;
        w62 w62Var = (eVar == null || (ao1Var = ((c6) eVar.a(c6.class)).f443651n) == null) ? null : (w62) ao1Var.getCustom(5);
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        if (w62Var != null && (list = w62Var.getList(1)) != null) {
            for (v62 v62Var : list) {
                j11.w0 w0Var = new j11.w0();
                w0Var.f275952b = v62Var.getString(0);
                w0Var.f275960f = v62Var.getString(2);
                ge geVar = new ge();
                if (v62Var.getBoolean(1)) {
                    geVar.f334410r = 1;
                } else if (v62Var.getBoolean(3)) {
                    geVar.f334410r = 2;
                } else if (v62Var.getBoolean(4)) {
                    geVar.f334410r = 3;
                }
                geVar.f334401f = 1;
                w0Var.f275965i = geVar;
                w0Var.f275967k = k4.f304092a.A1() ? 1176 : 1177;
                w0Var.G = new HalfScreenConfig(true, 10, null, false, null, false, null, null, false, v62Var.getInteger(5) == 1, null, null, false, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -516, 2047, null);
                w0Var.f275954c = j4.f304079a.x();
                arrayList.add(w0Var);
            }
        }
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            j11.w0 w0Var2 = (j11.w0) obj;
            if (x8.K0(w0Var2.f275952b)) {
                com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[checkPreRender] index:" + i16 + " fail, appId:" + w0Var2.f275952b, null);
                return;
            }
            boolean zAa = ((oc) ((b5) bv4.n0.c(b5.class))).aa(w0Var2.f275952b, j4.f304079a.x());
            com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[checkPreRender] index:" + i16 + " hasInstance:" + zAa + ",appId:" + w0Var2.f275952b + ",patch:" + w0Var2.f275960f, null);
            if (!zAa) {
                f373655a.b(eVar, w0Var2);
            }
            i16 = i17;
        }
    }

    public final void b(tb2.e eVar, j11.w0 w0Var) {
        j11.p0 p0Var = w0Var.f275965i;
        ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
        Integer numValueOf = geVar != null ? Integer.valueOf(geVar.f334410r) : null;
        if (numValueOf == null || numValueOf.intValue() != 1) {
            if (numValueOf != null && numValueOf.intValue() == 2) {
                c(w0Var);
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 3) {
                c(w0Var);
                com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[prepareEnv]", null);
                ((h4) bv4.n0.c(h4.class)).ze(r5.f83600x);
                f373656b = true;
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("[preRender] performanceLevel:");
        sb6.append(((Number) ((oh5.n) f373659e).getValue()).intValue());
        sb6.append(",appId:");
        sb6.append(w0Var.f275952b);
        sb6.append(",patch:");
        sb6.append(w0Var.f275960f);
        sb6.append(",type:");
        j4 j4Var = j4.f304079a;
        sb6.append(j4Var.x());
        sb6.append(",preloadIfFail:false");
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", sb6.toString(), null);
        if (x8.K0(w0Var.f275952b) || x8.K0(w0Var.f275960f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[preRender] fail, stack:" + new c4(), null);
        } else {
            w0Var.f275954c = j4Var.x();
            long jCurrentTimeMillis = System.currentTimeMillis();
            f373658d = true;
            ((oc) ((b5) bv4.n0.c(b5.class))).Pa(w0Var, new d2(eVar, w0Var, jCurrentTimeMillis, false));
        }
    }

    public final void c(j11.w0 w0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[preloadPkg],username:" + w0Var.f275950a + ",appId:" + w0Var.f275952b + ",path:" + w0Var.f275960f, null);
        if (!x8.K0(w0Var.f275950a) || !x8.K0(w0Var.f275952b)) {
            ((m5) bv4.n0.c(m5.class)).M7(w0Var.f275950a, w0Var.f275952b, 4);
            f373657c = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MiniProgramPreloadHelper", "[preloadPkg] fail, stack:" + new c4(), null);
        }
    }
}
