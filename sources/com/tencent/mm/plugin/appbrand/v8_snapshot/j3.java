package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.SystemClock;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotParams;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.mmdata.rpt.AndroidWAServiceLibSnapshotQualityStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public final class j3 {

    /* renamed from: a */
    public static final j3 f85495a = new j3();

    /* renamed from: b */
    public static final h3 f85496b = new h3();

    /* renamed from: c */
    public static final oh5.g f85497c = oh5.h.a(i3.f85487d);

    public final int a(com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var) {
        return (m0Var != null ? m0Var.ordinal() : -1) + 1;
    }

    public final boolean b() {
        return ((Boolean) ((oh5.n) f85497c).getValue()).booleanValue();
    }

    public final long c(g3 g3Var) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        return jUptimeMillis - f85496b.get().get(g3Var.f85471d, 1 + jUptimeMillis);
    }

    public final void d(g3 g3Var) {
        f85496b.get().put(g3Var.f85471d, SystemClock.uptimeMillis());
    }

    public final void e(boolean z16, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        long jC = c(g3.f85466f);
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = xVar != null ? xVar.M : null;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onAllocEmptySubContextEnd, costTimeMs: " + jC + ", allocSuccess: " + z16 + ", componentInitType: " + m0Var, null);
        }
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 8;
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52453l = a(m0Var);
            androidWAServiceLibSnapshotQualityStruct.f52448g = jC;
            androidWAServiceLibSnapshotQualityStruct.p(z16 ? "1" : "0");
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void f(ICommLibReader iCommLibReader, String str, boolean z16, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        String strT;
        long jC = c(g3.f85468h);
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = xVar != null ? xVar.M : null;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onAllocSnapshotSubContextEnd, costTimeMs: ");
            sb6.append(jC);
            sb6.append(", commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", contextName: ");
            sb6.append(str);
            sb6.append(", allocSuccess: ");
            sb6.append(z16);
            sb6.append(", componentInitType: ");
            sb6.append(m0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 11;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52453l = a(m0Var);
            androidWAServiceLibSnapshotQualityStruct.f52448g = jC;
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.q(z16 ? "1" : "0");
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void g(ICommLibReader iCommLibReader, String str) {
        String strT;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onAllocSnapshotSubContextStart, commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", contextName: ");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        d(g3.f85468h);
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 10;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void h(ICommLibReader iCommLibReader, String str, boolean z16, fk.k1 k1Var, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        long j16 = k1Var == null ? 0L : k1Var.f230024b - k1Var.f230023a;
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = xVar != null ? xVar.M : null;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onBootstrapMainContext, costTimeMs: ");
            sb6.append(j16);
            sb6.append(", commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", scriptName: ");
            sb6.append(str);
            sb6.append(", bootstrapSuccess: ");
            sb6.append(z16);
            sb6.append(", executeDetails: ");
            sb6.append(k1Var);
            sb6.append(", componentInitType: ");
            sb6.append(m0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 15;
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52453l = a(m0Var);
            androidWAServiceLibSnapshotQualityStruct.f52448g = j16;
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.q(String.valueOf((z16 ? 1 : -1) * (k1Var != null ? k1Var.codeCacheStatus : 0)));
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void i(ICommLibReader iCommLibReader, WxaPkgV8SnapshotInfo snapshotInfo, boolean z16, fk.k1 k1Var, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        String strT;
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        long j16 = k1Var == null ? 0L : k1Var.f230024b - k1Var.f230023a;
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = xVar != null ? xVar.M : null;
        k2.f85501a.getClass();
        boolean z17 = k2.f85503c;
        l3 l3Var = snapshotInfo.f85420h;
        if (z17) {
            StringBuilder sb6 = new StringBuilder("onBootstrapSnapshotMainContextEnd, costTimeMs: ");
            sb6.append(j16);
            sb6.append(", commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", category: ");
            sb6.append(l3Var);
            sb6.append(", bootstrapSuccess: ");
            sb6.append(z16);
            sb6.append(", executeDetails: ");
            sb6.append(k1Var);
            sb6.append(", componentInitType: ");
            sb6.append(m0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 17;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52453l = a(m0Var);
            androidWAServiceLibSnapshotQualityStruct.f52448g = j16;
            androidWAServiceLibSnapshotQualityStruct.p(String.valueOf(z16));
            androidWAServiceLibSnapshotQualityStruct.q(l3Var.f85527d);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void j(ICommLibReader iCommLibReader, WxaPkgV8SnapshotInfo snapshotInfo) {
        String strT;
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        k2.f85501a.getClass();
        boolean z16 = k2.f85503c;
        l3 l3Var = snapshotInfo.f85420h;
        if (z16) {
            StringBuilder sb6 = new StringBuilder("onBootstrapSnapshotMainContextStart, commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", category: ");
            sb6.append(l3Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 16;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.p(l3Var.f85527d);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void k(ICommLibReader iCommLibReader, String str, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        String strT;
        long jC = c(g3.f85469i);
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = xVar != null ? xVar.M : null;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onBootstrapSnapshotSubContextEnd, costTimeMs: ");
            sb6.append(jC);
            sb6.append(", commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", contextName: ");
            sb6.append(str);
            sb6.append(", componentInitType: ");
            sb6.append(m0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 13;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52453l = a(m0Var);
            androidWAServiceLibSnapshotQualityStruct.f52448g = jC;
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void l(ICommLibReader iCommLibReader, String str) {
        String strT;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onBootstrapSnapshotSubContextStart, commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", contextName: ");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        d(g3.f85469i);
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 12;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void m(ICommLibReader iCommLibReader, String str, List list, List list2, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        String string;
        fk.k1[] k1VarArr;
        Boolean[] boolArr;
        long jC = c(g3.f85467g);
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = xVar != null ? xVar.M : null;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onBootstrapSubContextEnd, costTimeMs: ");
            sb6.append(jC);
            sb6.append(", commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", scriptName: ");
            sb6.append(str);
            sb6.append(", bootstrapSuccess: ");
            sb6.append((list == null || (boolArr = (Boolean[]) list.toArray(new Boolean[0])) == null) ? null : ph5.s.b(boolArr));
            sb6.append(", executeDetails: ");
            if (list2 == null || (k1VarArr = (fk.k1[]) list2.toArray(new fk.k1[0])) == null) {
                string = null;
            } else {
                string = Arrays.toString(k1VarArr);
                kotlin.jvm.internal.o.f(string, "toString(...)");
            }
            sb6.append(string);
            sb6.append(", componentInitType: ");
            sb6.append(m0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        if (b()) {
            String strValueOf = "";
            if (list != null && list2 != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i16 = 0;
                while (true) {
                    int i17 = 1;
                    if (i16 < size) {
                        Boolean bool = (Boolean) list.get(i16);
                        if (bool == null) {
                            i17 = 0;
                        } else if (!kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                            if (!kotlin.jvm.internal.o.b(bool, Boolean.FALSE)) {
                                throw new oh5.j();
                            }
                            i17 = -1;
                        }
                        fk.k1 k1Var = (fk.k1) list2.get(i16);
                        arrayList.add(Integer.valueOf(i17 * (k1Var != null ? k1Var.codeCacheStatus : 0)));
                        i16++;
                    } else {
                        strValueOf = 1 == arrayList.size() ? String.valueOf(((Number) arrayList.get(0)).intValue()) : ph5.n0.e0(arrayList, "_", null, null, 0, null, null, 62, null);
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onBootstrapSubContextEnd, actionParams2: " + strValueOf, null);
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 9;
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52453l = a(m0Var);
            androidWAServiceLibSnapshotQualityStruct.f52448g = jC;
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.q(strValueOf);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void n(ICommLibReader iCommLibReader, String str) {
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onBootstrapSubContextStart, commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", scriptName: ");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        d(g3.f85467g);
    }

    public final void o(ICommLibReader iCommLibReader, WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo, long j16, long j17, boolean z16, com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        String strT;
        l3 l3Var;
        String str;
        long j18 = j16;
        long jC = c(g3.f85465e);
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = xVar != null ? xVar.M : null;
        boolean z17 = wxaPkgV8SnapshotInfo != null ? wxaPkgV8SnapshotInfo.f85426q : false;
        k2.f85501a.getClass();
        String str2 = "";
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onCreateIsolateEnd, ");
            sb6.append(wxaPkgV8SnapshotInfo != null ? "" : "not ");
            sb6.append("use snapshot, costTimeMs: ");
            sb6.append(jC);
            sb6.append(", isolateCreateCostMs: ");
            sb6.append(j18);
            sb6.append(", contextCreateCostMs: ");
            sb6.append(j17);
            sb6.append(", didRecover: ");
            sb6.append(z16);
            sb6.append(", isNodeSnapshot: ");
            sb6.append(z17);
            sb6.append(", commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", componentInitType: ");
            sb6.append(m0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        boolean z18 = wxaPkgV8SnapshotInfo != null;
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 7;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52453l = a(m0Var);
            boolean z19 = z18;
            androidWAServiceLibSnapshotQualityStruct.f52448g = j18 >= 0 ? j18 : jC;
            androidWAServiceLibSnapshotQualityStruct.p(z19 ? "1" : "0");
            androidWAServiceLibSnapshotQualityStruct.q(j17 >= 0 ? String.valueOf(j17) : "");
            if (wxaPkgV8SnapshotInfo != null && (l3Var = wxaPkgV8SnapshotInfo.f85420h) != null && (str = l3Var.f85527d) != null) {
                str2 = str;
            }
            androidWAServiceLibSnapshotQualityStruct.f52451j = androidWAServiceLibSnapshotQualityStruct.b("ActionParams3", str2, true);
            if (j18 < 0) {
                j18 = 0;
            }
            androidWAServiceLibSnapshotQualityStruct.f52452k = androidWAServiceLibSnapshotQualityStruct.b("ActionParams4", String.valueOf((jC - j18) - (j17 >= 0 ? j17 : 0L)), true);
            androidWAServiceLibSnapshotQualityStruct.f52454m = androidWAServiceLibSnapshotQualityStruct.b("ActionParams5", z16 ? "1" : "0", true);
            androidWAServiceLibSnapshotQualityStruct.f52455n = androidWAServiceLibSnapshotQualityStruct.b("ActionParams6", z17 ? "1" : "0", true);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void p(ICommLibReader iCommLibReader, WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo) {
        String strT;
        l3 l3Var;
        String str;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            if (wxaPkgV8SnapshotInfo != null) {
                StringBuilder sb6 = new StringBuilder("onCreateIsolateStart, use snapshot, commLibReader: ");
                sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
                sb6.append(", metaInfo: ");
                sb6.append(wxaPkgV8SnapshotInfo.f85425p);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
            } else {
                StringBuilder sb7 = new StringBuilder("onCreateIsolateStart, not use snapshot, commLibReader: ");
                sb7.append(iCommLibReader != null ? t(iCommLibReader) : null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb7.toString(), null);
            }
        }
        d(g3.f85465e);
        boolean z16 = wxaPkgV8SnapshotInfo != null;
        if (b()) {
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 6;
            String str2 = "";
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.p(z16 ? "1" : "0");
            if (wxaPkgV8SnapshotInfo != null && (l3Var = wxaPkgV8SnapshotInfo.f85420h) != null && (str = l3Var.f85527d) != null) {
                str2 = str;
            }
            androidWAServiceLibSnapshotQualityStruct.q(str2);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final void q(ICommLibReader commLibReader, CreateSnapshotParams params) {
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        kotlin.jvm.internal.o.g(params, "params");
        k2.f85501a.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onCreateSnapshotStart, commLibReader: " + t(commLibReader) + ", params: " + params, null);
        }
    }

    public final void r(ICommLibReader iCommLibReader, String str, String str2, String str3) {
        String strT;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            StringBuilder sb6 = new StringBuilder("onJsErrorInSnapshotContext, commLibReader: ");
            sb6.append(iCommLibReader != null ? t(iCommLibReader) : null);
            sb6.append(", contextName: ");
            sb6.append(str);
            sb6.append(", message: ");
            sb6.append(str2);
            sb6.append(", stackTrace: ");
            sb6.append(str3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
        }
        if (b()) {
            String str4 = "{message: '" + str2 + "', stack: '" + str3 + "'}";
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 14;
            if (iCommLibReader == null || (strT = t(iCommLibReader)) == null) {
                strT = "";
            }
            androidWAServiceLibSnapshotQualityStruct.r(strT);
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.q(eo.r0.b(str4, rv.f32703b));
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(ICommLibReader commLibReader, l3 category, int i16, int i17, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        kotlin.jvm.internal.o.g(category, "category");
        k2.f85501a.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onSnapshotUseBlock, commLibReader: " + t(commLibReader) + ", category: " + category + ", useExceptionCount: " + i16 + ", recoverCount: " + i17 + ", isV8VersionMisMatched: " + z16 + ", isSnapshotBad: " + z17, null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1923, 2);
        int i18 = z16;
        if (b()) {
            if (z17) {
                i18 = (z16 ? 1 : 0) | 2;
            }
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 3;
            androidWAServiceLibSnapshotQualityStruct.r(t(commLibReader));
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.p(String.valueOf(i16));
            androidWAServiceLibSnapshotQualityStruct.q(String.valueOf(i18));
            androidWAServiceLibSnapshotQualityStruct.f52451j = androidWAServiceLibSnapshotQualityStruct.b("ActionParams3", category.f85527d, true);
            androidWAServiceLibSnapshotQualityStruct.f52452k = androidWAServiceLibSnapshotQualityStruct.b("ActionParams4", String.valueOf(i17), true);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
    }

    public final String t(ICommLibReader iCommLibReader) {
        return "[" + iCommLibReader.i() + "][" + iCommLibReader.c1() + ']';
    }
}
