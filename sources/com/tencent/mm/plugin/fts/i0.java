package com.tencent.mm.plugin.fts;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes9.dex */
public class i0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ d0 f129221n;

    public i0(d0 d0Var, e0 e0Var) {
        this.f129221n = d0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "InitResourceTask";
    }

    @Override // fs2.c
    public boolean i() {
        x1 x1VarM;
        o("start");
        int i16 = 0;
        try {
            for (String str : new String(w6.O("assets:///fts/fts_t2s.txt", 0, -1)).split("\n")) {
                String[] strArrSplit = str.split(",");
                es2.s.f223702k.put(strArrSplit[0], strArrSplit[1]);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.PluginFTS", e16, e16.getMessage(), new Object[0]);
            this.f129221n.lb("LoadFTSPinYinFail");
        }
        o("t2s");
        try {
            String[] strArrSplit2 = new String(w6.O("assets:///fts/fts_py.txt", 0, -1)).split("\n");
            int i17 = 0;
            while (i17 < strArrSplit2.length) {
                String[] strArrSplit3 = strArrSplit2[i17].split(",");
                String str2 = strArrSplit3[i16];
                int length = strArrSplit3.length - 1;
                String[] strArr = new String[length];
                int i18 = i16;
                while (i18 < length) {
                    int i19 = i18 + 1;
                    if (i19 < strArrSplit3.length) {
                        strArr[i18] = strArrSplit3[i19];
                    }
                    i18 = i19;
                }
                if (length > 0) {
                    int i26 = i16;
                    while (i26 < length) {
                        String str3 = strArr[i26];
                        gs2.b bVar = es2.s.f223701j;
                        if (bVar.f255592a.add(str3)) {
                            char[] charArray = str3.toLowerCase().toCharArray();
                            gs2.c cVar = bVar.f255593b;
                            for (int i27 = i16; i27 < charArray.length; i27++) {
                                char c16 = charArray[i27];
                                int i28 = c16 - 'a';
                                gs2.c[] cVarArr = cVar.f255594a;
                                if (cVarArr[i28] == null) {
                                    cVarArr[i28] = new gs2.c(c16);
                                }
                                cVar = cVarArr[i28];
                            }
                            cVar.f255595b = true;
                        }
                        i26++;
                        i16 = 0;
                    }
                    es2.s.f223703l.put(str2, strArr);
                }
                i17++;
                i16 = 0;
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.FTS.PluginFTS", e17, e17.getMessage(), new Object[0]);
            this.f129221n.lb("LoadFTST2SFail");
        }
        o("py");
        es2.o oVar = es2.p.f223686b;
        j1.i();
        String strH = j1.u().h();
        z7 z7VarA = strH == null ? null : z7.a(strH);
        z2 z2VarO = a3.f199467a.o(z7VarA == null ? new z7(null, null, e8.k("FTS5IndexMicroMsg_encrypt.db", false, false), null, null) : new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/FTS5IndexMicroMsg_encrypt.db", false, false), z7VarA.f199966g, z7VarA.f199967h), null);
        oVar.f223680a = ((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L) / 1048576;
        oVar.f223681b = this.f129221n.f129185f.k(-301L, 0L);
        oVar.f223682c = this.f129221n.f129185f.k(-302L, 0L);
        oVar.f223684e = this.f129221n.f129185f.k(-303L, 0L);
        oVar.f223683d = this.f129221n.f129185f.k(-304L, 0L);
        long jK = this.f129221n.f129185f.k(-300L, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = es2.n.f223678a;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jK);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (timeInMillis == calendar.getTimeInMillis()) {
            m2.j("MicroMsg.FTS.PluginFTS", "not need to report fts data", null);
        } else {
            m2.j("MicroMsg.FTS.FTSReportApiLogic", "reportIDKeyFTSData %d %d %d %d %d", Long.valueOf(oVar.f223680a), Long.valueOf(oVar.f223681b), Long.valueOf(oVar.f223682c), Long.valueOf(oVar.f223684e), Long.valueOf(oVar.f223683d));
            ArrayList arrayList = new ArrayList();
            es2.p.a(arrayList, 729, 0, 1);
            if (oVar.f223680a > 1536) {
                es2.p.a(arrayList, 729, 1, 1);
            }
            if (oVar.f223681b >= 10000) {
                es2.p.a(arrayList, 729, 2, 1);
            }
            if (oVar.f223682c >= 5000) {
                es2.p.a(arrayList, 729, 3, 1);
            }
            if (oVar.f223684e >= 10000) {
                es2.p.a(arrayList, 729, 4, 1);
            }
            if (oVar.f223683d >= 1000000) {
                es2.p.a(arrayList, 729, 5, 1);
            }
            ql3.f.INSTANCE.b(arrayList, false);
            this.f129221n.f129185f.p(-300L, jCurrentTimeMillis);
        }
        o("reportData");
        m2.j("MicroMsg.FTS.PluginFTS", "ftsDBSize: %s mainEnDBPath:%s", x8.g0(w6.l(j1.u().h() + "FTS5IndexMicroMsg_encrypt.db")), x8.g0(w6.l(j1.u().g())));
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{T2S: %d PY: %d}", Integer.valueOf(es2.s.f223702k.size()), Integer.valueOf(es2.s.f223703l.size()));
    }
}
