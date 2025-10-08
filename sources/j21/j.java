package j21;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.mmdata.rpt.WAQualityReportStruct;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.report.quality.f1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import ph5.n0;

/* loaded from: classes8.dex */
public final class j {

    /* renamed from: a */
    public static final j f276192a = new j();

    /* renamed from: b */
    public static final ConcurrentSkipListSet f276193b = new ConcurrentSkipListSet(h.f276191d);

    /* renamed from: c */
    public static final int[] f276194c = {31, 34, 37};

    /* renamed from: d */
    public static final int[] f276195d = {32, 35, 38};

    /* renamed from: e */
    public static final int[] f276196e = {33, 36, 39};

    public final void a(int[] iArr) {
        int i16;
        ArrayList<IDKey> arrayList = new ArrayList();
        arrayList.add(new IDKey(365, iArr[0], 1));
        f fVar = f.f276188a;
        LinkedHashMap linkedHashMap = f.f276190c;
        synchronized (linkedHashMap) {
            if (linkedHashMap.size() > 0) {
                Set setKeySet = linkedHashMap.keySet();
                kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
                i16 = ((c) n0.f0(setKeySet)).f276184h;
            } else {
                i16 = -1;
            }
        }
        if (i16 == 4) {
            arrayList.add(new IDKey(365, iArr[2], 1));
        } else if (i16 >= 0) {
            arrayList.add(new IDKey(365, iArr[1], 1));
        }
        if (m2.g() <= 1) {
            for (IDKey iDKey : arrayList) {
                iDKey.GetID();
                iDKey.GetKey();
            }
        }
        g0.INSTANCE.j(arrayList, false, false);
    }

    public final void b() {
        Iterator it = f276193b.iterator();
        while (it.hasNext()) {
            f1 f1Var = (f1) ((g) it.next());
            WAQualityReportStruct wAQualityReportStructB = f1Var.b();
            wAQualityReportStructB.f59110m = 1L;
            wAQualityReportStructB.f59111n = a3.q() ? 2L : 1L;
            f1Var.c(wAQualityReportStructB, f1Var.a());
            g3 g3VarD0 = f1Var.f83104a.d0();
            String currentUrl = g3VarD0 != null ? g3VarD0.getCurrentUrl() : null;
            if (currentUrl == null) {
                currentUrl = "";
            }
            wAQualityReportStructB.f59118u = wAQualityReportStructB.b("QualityIssueHappenPagePath", ym5.l.t(r0.a(currentUrl), 0, 1024), true);
            m2.j("MicroMsg.AppBrand.QualityRuntimeErrorContextReporter", "report 25465 " + wAQualityReportStructB.n(), null);
            if (a3.q()) {
                g0.INSTANCE.p(25465, wAQualityReportStructB.m(), true, true, true);
            } else {
                com.tencent.mm.plugin.appbrand.report.d dVar = com.tencent.mm.plugin.appbrand.report.d.f82743a;
                String strM = wAQualityReportStructB.m();
                kotlin.jvm.internal.o.f(strM, "toRptValue(...)");
                dVar.c(25465, 1, true, true, true, strM);
                com.tencent.mm.plugin.appbrand.report.d.f(true);
            }
        }
    }
}
