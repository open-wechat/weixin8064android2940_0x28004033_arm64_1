package com.tencent.mm.plugin.fts.ui;

import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.mmdata.rpt.UniverSearchExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.UniverSearchStruct;
import com.tencent.mm.autogen.mmdata.rpt.UniversalSubSearchStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public abstract class m2 {

    /* renamed from: a */
    public static final Set f129808a;

    /* renamed from: b */
    public static Boolean f129809b;

    static {
        new AtomicBoolean(false);
        new AtomicInteger(0);
        HashSet hashSet = new HashSet();
        f129808a = hashSet;
        hashSet.addAll(Arrays.asList(6L, 8L, 9L, 18L, 23L, 29L, 32L));
        f129809b = null;
    }

    public static Object a(Object obj, Object obj2) {
        if (f129809b == null) {
            f129809b = Boolean.valueOf(nt0.b2.X());
        }
        return !f129809b.booleanValue() ? obj : obj2;
    }

    public static final int b(int i16, int i17, boolean z16) {
        if (z16) {
            return 15;
        }
        if (i16 == 131072) {
            if (i17 == 11) {
                return 8;
            }
            switch (i17) {
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 5;
                case 6:
                    return 6;
                case 7:
                    return 7;
                default:
                    switch (i17) {
                        case 15:
                            return 16;
                        case 16:
                            return 10;
                        case 17:
                        case 18:
                            return 9;
                        default:
                            return 0;
                    }
            }
        }
        if (i16 != 131075) {
            if (i16 == 131081) {
                return 19;
            }
            return i16 == 65536 ? 17 : 0;
        }
        if (i17 == 1) {
            return 12;
        }
        if (i17 == 2) {
            return 13;
        }
        if (i17 == 3) {
            return 14;
        }
        if (i17 == 5) {
            return 12;
        }
        if (i17 == 6) {
            return 13;
        }
        if (i17 == 7) {
            return 14;
        }
        switch (i17) {
            default:
                switch (i17) {
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                        break;
                    default:
                        return 0;
                }
            case 29:
            case 30:
            case 31:
            case 32:
                return 11;
        }
    }

    public static int c(int i16) {
        switch (i16) {
            case 29:
                return 1;
            case 30:
                return 2;
            case 31:
                return 3;
            case 32:
                return 4;
            case 33:
            default:
                return 0;
            case 34:
                return 5;
            case 35:
            case 36:
                return 6;
            case 37:
                return 16;
        }
    }

    public static boolean d(long j16) {
        if (f129809b == null) {
            f129809b = Boolean.valueOf(nt0.b2.X());
        }
        if (f129809b.booleanValue()) {
            return ((HashSet) f129808a).contains(Long.valueOf(j16));
        }
        return false;
    }

    public static void e(js2.g gVar, ts2.e eVar) {
        int i16;
        int iG1;
        int i17 = gVar.f283911i;
        String str = gVar.f283913k;
        int iB = b(gVar.f283914l, gVar.f283915m, gVar.k());
        switch (gVar.f283903a) {
            case 1:
                i16 = 3;
                break;
            case 2:
                i16 = 4;
                break;
            case 3:
                i16 = 10;
                break;
            case 4:
                i16 = 5;
                break;
            case 5:
            case 20:
                i16 = 11;
                break;
            case 6:
                i16 = 12;
                break;
            case 7:
            case 8:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 18:
            default:
                return;
            case 9:
                tv0.x xVar = new tv0.x();
                String strG = gVar.g();
                if (strG != null) {
                    strG = strG.replaceAll(",", " ");
                }
                xVar.a("20KeyWordId", strG + ",");
                xVar.a("21ViewType", "2,");
                xVar.a("22OpType", "2,");
                xVar.a("23ResultCount", ",");
                xVar.a("24ClickPos", gVar.f283912j + ",");
                xVar.a("25ClickAppUserName", gVar.f283916n + ",");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSReportLogic", "report oreh LocalSearchWeApp(13963), %s", xVar.c());
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13963, xVar);
                i16 = 19;
                break;
            case 10:
                i16 = 20;
                break;
            case 13:
                i16 = 21;
                break;
            case 17:
                i16 = 31;
                break;
            case 19:
                i16 = 33;
                break;
            case 21:
                i16 = 36;
                break;
        }
        UniversalSubSearchStruct universalSubSearchStruct = new UniversalSubSearchStruct();
        if (gVar instanceof rs2.s1) {
            rs2.s1 s1Var = (rs2.s1) gVar;
            boolean zN = nt0.b2.N(s1Var.f349153r);
            fs2.w wVar = s1Var.f349152q;
            long j16 = wVar.f233146f / 1000;
            long j17 = wVar.f233144d;
            p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(s1Var.f349154s);
            if (p3VarP != null) {
                iG1 = p3VarP.g1();
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FTS.FTSReportLogic", "11310 conv null", null);
                iG1 = 0;
            }
            universalSubSearchStruct.f58550o = j16;
            universalSubSearchStruct.f58551p = 0L;
            universalSubSearchStruct.f58552q = j17;
            universalSubSearchStruct.f58553r = zN ? 1L : 0L;
            universalSubSearchStruct.f58554s = iG1;
            universalSubSearchStruct.f58555t = 0L;
        }
        if (i16 == 33 && (gVar instanceof rs2.u1)) {
            if (com.tencent.mm.storage.d3.z3(((rs2.u1) gVar).f349035s)) {
                universalSubSearchStruct.F = 1L;
            } else {
                universalSubSearchStruct.F = 2L;
            }
            int i18 = gVar.f283915m;
            if (i18 == 1 || i18 == 2 || i18 == 3) {
                universalSubSearchStruct.G = 1L;
            } else {
                universalSubSearchStruct.G = 2L;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j18 = eVar.f366792a;
        long j19 = jCurrentTimeMillis - j18;
        if (j19 < 0 || j18 == 0) {
            j19 = 0;
        }
        universalSubSearchStruct.f58539d = gVar.f283910h;
        long j26 = i16;
        universalSubSearchStruct.f58540e = j26;
        long j27 = i17;
        universalSubSearchStruct.f58541f = j27;
        boolean z16 = x8.f182599a;
        universalSubSearchStruct.f58542g = universalSubSearchStruct.b("SearchId", (String) a(str == null ? "" : str, ""), true);
        universalSubSearchStruct.f58543h = ((Long) a(0L, 0L)).longValue();
        long j28 = iB;
        universalSubSearchStruct.f58544i = j28;
        universalSubSearchStruct.f58545j = gVar.h();
        universalSubSearchStruct.f58546k = c(gVar.e());
        universalSubSearchStruct.f58547l = universalSubSearchStruct.b("ItemName", gVar.d(), true);
        universalSubSearchStruct.f58548m = j19;
        universalSubSearchStruct.f58549n = eVar.f366794c;
        universalSubSearchStruct.f58556u = universalSubSearchStruct.b("Query", "", true);
        universalSubSearchStruct.f58557v = 0L;
        universalSubSearchStruct.f58558w = universalSubSearchStruct.b("MatchStr", "", true);
        universalSubSearchStruct.f58559x = universalSubSearchStruct.b("MyRecentMsgCount", "", true);
        universalSubSearchStruct.f58560y = universalSubSearchStruct.b("MyRecentSearchCount", "", true);
        universalSubSearchStruct.f58561z = universalSubSearchStruct.b("MyRecentSearchDays", "", true);
        universalSubSearchStruct.A = 0L;
        universalSubSearchStruct.B = universalSubSearchStruct.b("UniSearchId", "", true);
        universalSubSearchStruct.C = universalSubSearchStruct.b("TrainScore", "", true);
        universalSubSearchStruct.D = es2.p.f223687c;
        universalSubSearchStruct.E = ((Long) a(Long.valueOf(eVar.f366795d), 0L)).longValue();
        universalSubSearchStruct.k();
        ((r10.k) ((s10.j) bv4.n0.c(s10.j.class))).getClass();
        if (gVar instanceof im4.f) {
            String strAa = ((r10.k) ((s10.j) bv4.n0.c(s10.j.class))).aa(gVar);
            UniverSearchStruct univerSearchStruct = new UniverSearchStruct();
            univerSearchStruct.f58502d = gVar.f283910h;
            univerSearchStruct.f58504e = j26;
            univerSearchStruct.f58506f = j27;
            univerSearchStruct.f58508g = 1L;
            univerSearchStruct.f58510h = j27;
            if (str == null) {
                str = "";
            }
            univerSearchStruct.f58512i = univerSearchStruct.b("SearchId", (String) a(str, ""), true);
            univerSearchStruct.f58514j = ((Long) a(0L, 0L)).longValue();
            univerSearchStruct.f58516k = j28;
            univerSearchStruct.f58518l = 0L;
            univerSearchStruct.f58520m = gVar.h();
            univerSearchStruct.f58522n = c(gVar.e());
            univerSearchStruct.p(gVar.d());
            univerSearchStruct.f58526p = j19;
            univerSearchStruct.f58528q = 0L;
            univerSearchStruct.f58529r = 0L;
            univerSearchStruct.f58530s = 0L;
            univerSearchStruct.f58531t = 0L;
            univerSearchStruct.f58532u = 0L;
            univerSearchStruct.f58533v = 0L;
            univerSearchStruct.f58534w = 0L;
            univerSearchStruct.f58535x = 0L;
            univerSearchStruct.f58536y = 0L;
            univerSearchStruct.f58537z = univerSearchStruct.b("UniSearchId", String.valueOf(es2.p.f223687c), true);
            univerSearchStruct.A = univerSearchStruct.b("Query", gVar.g(), true);
            univerSearchStruct.B = 0L;
            univerSearchStruct.C = 0L;
            univerSearchStruct.D = 2L;
            univerSearchStruct.E = univerSearchStruct.b("HasSHowType", "", true);
            univerSearchStruct.F = univerSearchStruct.b("VoiceInfo", "", true);
            univerSearchStruct.G = univerSearchStruct.b("SessionId", "", true);
            univerSearchStruct.H = 1L;
            univerSearchStruct.I = 0L;
            univerSearchStruct.f58498J = 0L;
            univerSearchStruct.K = 0L;
            univerSearchStruct.L = 0L;
            univerSearchStruct.M = 0L;
            univerSearchStruct.N = 0L;
            univerSearchStruct.O = 0L;
            univerSearchStruct.P = 0L;
            univerSearchStruct.Q = univerSearchStruct.b("GroupId", "", true);
            univerSearchStruct.q("");
            univerSearchStruct.S = univerSearchStruct.b("MyRecentMsgCount", "", true);
            univerSearchStruct.T = univerSearchStruct.b("MyRecentSearchCount", "", true);
            univerSearchStruct.U = univerSearchStruct.b("MyRecentSearchDays", "", true);
            univerSearchStruct.V = 0L;
            univerSearchStruct.W = univerSearchStruct.b("TophitsCount", "", true);
            univerSearchStruct.X = univerSearchStruct.b("TrainScore", "", true);
            univerSearchStruct.Y = es2.p.f223687c;
            univerSearchStruct.Z = es2.p.f223688d;
            univerSearchStruct.f58509g0 = univerSearchStruct.b("NewSessionIdStr", "" + es2.p.f223687c, true);
            univerSearchStruct.f58511h0 = univerSearchStruct.b("NewSearchIdStr", (String) a("" + es2.p.f223688d, ""), true);
            univerSearchStruct.f58499a0 = univerSearchStruct.b("strDocId", "", true);
            univerSearchStruct.f58500b0 = univerSearchStruct.b("ClickedAppId", gVar.b(), true);
            univerSearchStruct.f58501c0 = univerSearchStruct.b("ClickedFinder", gVar.c(), true);
            univerSearchStruct.f58503d0 = 0L;
            univerSearchStruct.f58505e0 = 0L;
            univerSearchStruct.f58517k0 = 0L;
            univerSearchStruct.f58525o0 = 2L;
            univerSearchStruct.f58523n0 = univerSearchStruct.b("weshopBuffer", strAa, true);
            univerSearchStruct.f58527p0 = univerSearchStruct.b("extInfo", eVar.f366797f, true);
            univerSearchStruct.k();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:325:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x05a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(js2.g r21, ts2.k r22) {
        /*
            Method dump skipped, instructions count: 1494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.m2.f(js2.g, ts2.k):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void g(js2.g r7, int r8, boolean r9) {
        /*
            int r0 = r7.f283914l
            r1 = 65536(0x10000, float:9.1835E-41)
            if (r0 == r1) goto L7
            return
        L7:
            int r0 = r7.f283908f
            r1 = 4
            r2 = 1
            r3 = 6
            r4 = 2
            r5 = 5
            if (r0 == r2) goto L23
            if (r0 == r4) goto L23
            r6 = 3
            if (r0 == r6) goto L23
            if (r0 == r1) goto L23
            if (r0 == r5) goto L1a
            return
        L1a:
            if (r8 != r2) goto L1e
            r0 = r3
            goto L23
        L1e:
            if (r8 != r4) goto L22
            r0 = r5
            goto L23
        L22:
            return
        L23:
            boolean r8 = r7 instanceof rs2.m0
            if (r8 == 0) goto L33
            r8 = r7
            rs2.m0 r8 = (rs2.m0) r8
            java.lang.String r8 = r8.f349090s
            boolean r8 = com.tencent.mm.storage.d3.f4(r8)
            if (r8 == 0) goto L65
            goto L67
        L33:
            r8 = r7
            rs2.p0 r8 = (rs2.p0) r8
            java.lang.String r8 = r8.f349121s
            boolean r2 = com.tencent.mm.storage.d3.E4(r8)
            if (r2 == 0) goto L40
            r1 = r4
            goto L68
        L40:
            boolean r2 = com.tencent.mm.storage.d3.d4(r8)
            if (r2 == 0) goto L47
            goto L68
        L47:
            boolean r1 = com.tencent.mm.storage.d3.g4(r8)
            if (r1 != 0) goto L67
            boolean r1 = com.tencent.mm.storage.d3.f4(r8)
            if (r1 == 0) goto L54
            goto L67
        L54:
            boolean r1 = com.tencent.mm.storage.d3.z3(r8)
            if (r1 != 0) goto L65
            java.lang.String r1 = "appbrandcustomerservicemsg"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L63
            goto L65
        L63:
            r1 = 7
            goto L68
        L65:
            r1 = r3
            goto L68
        L67:
            r1 = r5
        L68:
            com.tencent.mm.autogen.mmdata.rpt.GlobalMsgSearchResultClickStruct r8 = new com.tencent.mm.autogen.mmdata.rpt.GlobalMsgSearchResultClickStruct
            r8.<init>()
            int r7 = r7.f()
            long r2 = (long) r7
            r8.f55527d = r2
            long r2 = (long) r0
            r8.f55528e = r2
            long r0 = (long) r1
            r8.f55530g = r0
            if (r9 == 0) goto L7f
            r0 = 1
            goto L81
        L7f:
            r0 = 0
        L81:
            r8.f55529f = r0
            r8.o()
            r8.k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.m2.g(js2.g, int, boolean):void");
    }

    public static void h(ts2.k kVar) {
        String str = kVar.f366828a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%d,%s,%s", str, 3, 1, Integer.valueOf(kVar.f366831d), Integer.valueOf(kVar.f366835h), Integer.valueOf(kVar.f366845r), 0, 0, Long.valueOf(es2.p.f223687c), Integer.valueOf(kVar.f366833f), Integer.valueOf(kVar.f366840m), 0, Long.valueOf(System.currentTimeMillis()), 0, Long.valueOf(es2.p.f223687c));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSReportLogic", "reportKvQuery %d %s", 16050, str2);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(16050, str2);
    }

    public static void i(int i16, long j16) {
        if (i16 == 0 || i16 == 3 || i16 == 6 || i16 == 9 || i16 == 12) {
            IDKey iDKey = new IDKey();
            iDKey.SetID(79);
            iDKey.SetKey(i16 + 1);
            iDKey.SetValue((int) j16);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(79);
            iDKey2.SetKey(i16 + 2);
            iDKey2.SetValue(1L);
            ArrayList arrayList = new ArrayList();
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, false, false);
        }
    }

    public static void j(ts2.e eVar) {
        int i16;
        int i17;
        int i18;
        if (x8.K0(eVar.f366796e)) {
            return;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wanet_search, 0);
        long j16 = eVar.f366792a - eVar.f366793b;
        if (j16 < 0) {
            j16 = 0;
        }
        UniverSearchExposeStruct univerSearchExposeStruct = new UniverSearchExposeStruct();
        univerSearchExposeStruct.f58477d = eVar.f366795d;
        univerSearchExposeStruct.f58478e = es2.p.f223687c;
        univerSearchExposeStruct.f58479f = univerSearchExposeStruct.b("Query", eVar.f366796e, true);
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = ((ArrayList) eVar.f366799h).iterator();
        while (it.hasNext()) {
            fs2.e eVar2 = (fs2.e) it.next();
            if (eVar2.f233048c != 0 && (i16 = eVar2.f233047b) != Integer.MAX_VALUE) {
                stringBuffer.append(i16);
                stringBuffer.append("#");
                stringBuffer.append(eVar2.f233048c);
                stringBuffer.append("#");
                stringBuffer.append(eVar2.f233050e);
                stringBuffer.append("#");
                stringBuffer.append(eVar2.f233051f);
                stringBuffer.append("#");
                if (!si.f.f(eVar2.f233055j) && ((i17 = eVar2.f233048c) == 31 || (i18 = eVar2.f233053h) == 31 || i17 == 19 || i18 == 19 || i17 == 5 || i18 == 5 || i17 == 2 || i17 == 36)) {
                    stringBuffer.append(eVar2.f233055j);
                }
                stringBuffer.append("#");
                stringBuffer.append(eVar2.f233056k);
                stringBuffer.append("#");
                stringBuffer.append(eVar2.f233057l);
                stringBuffer.append("#");
                stringBuffer.append(eVar2.f233046a);
                stringBuffer.append("#");
                if (eVar2.f233048c == 36) {
                    stringBuffer.append(2);
                } else {
                    stringBuffer.append(eVar2.f233049d);
                }
                stringBuffer.append("|");
            }
        }
        univerSearchExposeStruct.f58480g = univerSearchExposeStruct.b("ExposeItems", stringBuffer.toString(), true);
        univerSearchExposeStruct.f58481h = 2;
        univerSearchExposeStruct.f58482i = 1;
        univerSearchExposeStruct.f58483j = univerSearchExposeStruct.b("ClickType", "36#", true);
        univerSearchExposeStruct.f58484k = univerSearchExposeStruct.b("ModuleRes", "36#" + eVar.f366794c, true);
        univerSearchExposeStruct.f58485l = j16;
        univerSearchExposeStruct.f58486m = (long) iSa;
        univerSearchExposeStruct.f58487n = 2L;
        univerSearchExposeStruct.f58492s = eVar.f366795d;
        univerSearchExposeStruct.f58493t = es2.p.f223687c;
        univerSearchExposeStruct.f58494u = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("[");
        List list = eVar.f366798g;
        StringBuilder sb7 = new StringBuilder();
        Iterator it5 = ((ArrayList) list).iterator();
        if (it5.hasNext()) {
            while (true) {
                sb7.append((CharSequence) it5.next());
                if (!it5.hasNext()) {
                    break;
                } else {
                    sb7.append((CharSequence) ";");
                }
            }
        }
        sb6.append(sb7.toString());
        sb6.append("]");
        univerSearchExposeStruct.f58495v = univerSearchExposeStruct.b("weshopBuffer", sb6.toString(), true);
        univerSearchExposeStruct.f58496w = 2L;
        univerSearchExposeStruct.f58497x = univerSearchExposeStruct.b("extInfo", eVar.f366797f, true);
        univerSearchExposeStruct.k();
    }

    public static void k(ts2.k kVar) {
        String str;
        int i16;
        int i17;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wanet_search, 0);
        long j16 = kVar.f366830c - kVar.f366829b;
        if (j16 < 0) {
            j16 = 0;
        }
        UniverSearchExposeStruct univerSearchExposeStruct = new UniverSearchExposeStruct();
        univerSearchExposeStruct.f58477d = kVar.A;
        univerSearchExposeStruct.f58478e = es2.p.f223687c;
        univerSearchExposeStruct.f58479f = univerSearchExposeStruct.b("Query", kVar.f366828a, true);
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = (ArrayList) kVar.M;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            fs2.e eVar = (fs2.e) it.next();
            kVar.c(eVar.f233047b);
            String str2 = eVar.f233052g;
            if (eVar.f233048c != 0) {
                if (eVar.f233047b != Integer.MAX_VALUE) {
                    if (str2.startsWith("SOSRelevant:") || eVar.f233052g.startsWith("SOSItemRelevant:")) {
                        int iC = kVar.c(eVar.f233047b) + eVar.f233046a;
                        if (eVar.f233047b == 0) {
                            iC++;
                        }
                        if (eVar.f233052g.startsWith("SOSRelevant:") && (kVar.f366847t > 0 || kVar.f366848u > 0)) {
                            iC++;
                        }
                        stringBuffer.append(iC);
                    } else {
                        stringBuffer.append(kVar.c(eVar.f233047b));
                    }
                    stringBuffer.append("#");
                    stringBuffer.append(eVar.f233048c);
                    stringBuffer.append("#");
                    stringBuffer.append(eVar.f233050e);
                    stringBuffer.append("#");
                    stringBuffer.append(eVar.f233051f);
                    stringBuffer.append("#");
                    if (!si.f.f(eVar.f233055j) && ((i16 = eVar.f233048c) == 31 || (i17 = eVar.f233053h) == 31 || i16 == 19 || i17 == 19 || i16 == 5 || i17 == 5 || i16 == 2 || i16 == 36)) {
                        stringBuffer.append(eVar.f233055j);
                    }
                    stringBuffer.append("#");
                    stringBuffer.append(eVar.f233056k);
                    stringBuffer.append("#");
                    stringBuffer.append(eVar.f233057l);
                    stringBuffer.append("#");
                    stringBuffer.append(eVar.f233046a);
                    stringBuffer.append("#");
                    stringBuffer.append(eVar.f233049d);
                    stringBuffer.append("|");
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSearchStaticsObj", "getExposeItemsStr, " + stringBuffer.toString(), null);
        univerSearchExposeStruct.f58480g = univerSearchExposeStruct.b("ExposeItems", stringBuffer.toString(), true);
        univerSearchExposeStruct.f58481h = kVar.B ? 2 : 1;
        univerSearchExposeStruct.f58482i = kVar.C > 0 ? 1 : 0;
        StringBuffer stringBuffer2 = new StringBuffer();
        Iterator it5 = ((ArrayList) kVar.D).iterator();
        while (it5.hasNext()) {
            stringBuffer2.append(((Integer) it5.next()).intValue());
            stringBuffer2.append("#");
        }
        univerSearchExposeStruct.f58483j = univerSearchExposeStruct.b("ClickType", stringBuffer2.toString(), true);
        StringBuffer stringBuffer3 = new StringBuffer();
        if (kVar.f366831d > 0) {
            stringBuffer3.append("2#");
            stringBuffer3.append(kVar.f366831d);
            stringBuffer3.append("|");
        }
        if (kVar.f366832e > 0) {
            stringBuffer3.append("3#");
            stringBuffer3.append(kVar.f366832e);
            stringBuffer3.append("|");
        }
        if (kVar.f366833f > 0) {
            stringBuffer3.append("4#");
            stringBuffer3.append(kVar.f366833f);
            stringBuffer3.append("|");
        }
        if (kVar.f366834g > 0) {
            stringBuffer3.append("20#");
            stringBuffer3.append(kVar.f366834g);
            stringBuffer3.append("|");
        }
        if (kVar.f366835h > 0) {
            stringBuffer3.append("5#");
            stringBuffer3.append(kVar.f366835h);
            stringBuffer3.append("|");
        }
        if (kVar.f366840m > 0) {
            stringBuffer3.append("11#");
            stringBuffer3.append(kVar.f366840m);
            stringBuffer3.append("|");
        }
        if (kVar.f366841n > 0) {
            stringBuffer3.append("22#");
            stringBuffer3.append(kVar.f366841n);
            stringBuffer3.append("|");
        }
        if (kVar.f366842o > 0) {
            stringBuffer3.append("10#");
            stringBuffer3.append(kVar.f366842o);
            stringBuffer3.append("|");
        }
        if (kVar.f366845r > 0) {
            stringBuffer3.append("19#");
            stringBuffer3.append(kVar.f366845r);
            stringBuffer3.append("|");
        }
        if (kVar.f366843p > 0) {
            stringBuffer3.append("12#");
            stringBuffer3.append(kVar.f366843p);
            stringBuffer3.append("|");
        }
        if (kVar.f366838k > 0) {
            stringBuffer3.append("31#");
            stringBuffer3.append(kVar.f366838k);
            stringBuffer3.append("|");
        }
        if (kVar.f366850w > 0) {
            stringBuffer3.append("23#");
            stringBuffer3.append(kVar.f366850w);
            stringBuffer3.append("|");
        }
        if (kVar.f366849v > 0) {
            stringBuffer3.append("32#");
            stringBuffer3.append(kVar.f366849v);
            stringBuffer3.append("|");
        }
        if (kVar.f366847t > 0) {
            stringBuffer3.append("8#");
            stringBuffer3.append(kVar.f366847t);
            stringBuffer3.append("|");
        }
        if (kVar.f366848u > 0) {
            stringBuffer3.append("9#");
            stringBuffer3.append(kVar.f366848u);
            stringBuffer3.append("|");
        }
        if (kVar.f366836i > 0) {
            stringBuffer3.append("33#");
            stringBuffer3.append(kVar.f366836i);
            stringBuffer3.append("|");
        }
        ArrayList arrayList2 = (ArrayList) kVar.L;
        if (!arrayList2.isEmpty()) {
            stringBuffer3.append("36#");
            stringBuffer3.append(arrayList2.size());
            stringBuffer3.append("|");
        }
        univerSearchExposeStruct.f58484k = univerSearchExposeStruct.b("ModuleRes", stringBuffer3.toString(), true);
        univerSearchExposeStruct.f58485l = j16;
        univerSearchExposeStruct.f58486m = iSa;
        univerSearchExposeStruct.f58487n = kVar.f366852y;
        StringBuffer stringBuffer4 = new StringBuffer();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            fs2.e eVar2 = (fs2.e) it6.next();
            if (eVar2.f233048c != 0 && eVar2.f233053h != 0) {
                stringBuffer4.append(eVar2.f233047b);
                stringBuffer4.append("#");
                stringBuffer4.append(eVar2.f233048c);
                stringBuffer4.append("#");
                stringBuffer4.append(eVar2.f233053h);
                stringBuffer4.append("|");
            }
        }
        univerSearchExposeStruct.f58488o = univerSearchExposeStruct.b("ExposeSubItems", stringBuffer4.toString(), true);
        Iterator it7 = arrayList.iterator();
        while (true) {
            if (!it7.hasNext()) {
                str = "";
                break;
            }
            fs2.e eVar3 = (fs2.e) it7.next();
            if (eVar3.f233048c == 27) {
                str = eVar3.f233054i;
                break;
            }
        }
        univerSearchExposeStruct.f58489p = univerSearchExposeStruct.b("strDocId", str, true);
        univerSearchExposeStruct.f58492s = kVar.A;
        univerSearchExposeStruct.f58493t = es2.p.f223687c;
        univerSearchExposeStruct.f58494u = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("[");
        StringBuilder sb7 = new StringBuilder();
        Iterator it8 = arrayList2.iterator();
        if (it8.hasNext()) {
            while (true) {
                sb7.append((CharSequence) it8.next());
                if (!it8.hasNext()) {
                    break;
                } else {
                    sb7.append((CharSequence) ";");
                }
            }
        }
        sb6.append(sb7.toString());
        sb6.append(']');
        univerSearchExposeStruct.f58495v = univerSearchExposeStruct.b("weshopBuffer", sb6.toString(), true);
        univerSearchExposeStruct.f58496w = 1L;
        univerSearchExposeStruct.f58497x = univerSearchExposeStruct.b("extInfo", kVar.K, true);
        univerSearchExposeStruct.k();
    }

    public static void l(String str, boolean z16, int i16, int i17) {
        m(str, z16, i16, i17, new ts2.k());
    }

    public static void m(String str, boolean z16, int i16, int i17, ts2.k kVar) {
        int i18 = 2;
        int i19 = z16 ? 3 : i16 > 0 ? 2 : 1;
        if (i17 != -15 && i17 != -5 && i17 != -4 && i17 != -3 && i17 != -2 && i17 != -1) {
            i18 = i17 != 0 ? 0 : 1;
        }
        String str2 = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%d,%s,%s,%s", str, Integer.valueOf(i19), Integer.valueOf(i18), Integer.valueOf(kVar.f366831d), Integer.valueOf(kVar.f366835h), Integer.valueOf(kVar.f366845r), 0, 0, Long.valueOf(es2.p.f223687c), Integer.valueOf(kVar.f366833f), Integer.valueOf(kVar.f366840m), 0, Long.valueOf(System.currentTimeMillis()), 0, Long.valueOf(es2.p.f223687c), Long.valueOf(kVar.A));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSReportLogic", "reportKvQuery %d %s", 11062, str2);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(11062, str2);
    }
}
