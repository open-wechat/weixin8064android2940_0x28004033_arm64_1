package oy1;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.SystemClock;
import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.autogen.events.SessionConfigChangeEvent;
import com.tencent.mm.autogen.events.SessionEdgeScriptChangeEvent;
import com.tencent.mm.autogen.events.SessionEdgeSqlChangeEvent;
import com.tencent.mm.autogen.events.SessionPageConfigChangeEvent;
import com.tencent.mm.autogen.events.SessionUBAConfigChangeEvent;
import com.tencent.mm.autogen.events.SessionViewBlackListChangeEvent;
import com.tencent.mm.autogen.mmdata.rpt.XExptClientRptStruct;
import com.tencent.mm.plugin.expt.ui.ExptAppDebugUI;
import com.tencent.mm.plugin.expt.ui.ExptDebugUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dl.st;
import dl.tt;
import dl.ut;
import dl.vt;
import dl.wt;
import gl4.o;
import iw1.b0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import rj.v;
import v55.c1;
import v55.y;
import wq4.b8;

@cv4.b(dependencies = {gw1.l.class})
/* loaded from: classes8.dex */
public class e extends w implements e0 {

    /* renamed from: d */
    public final sy1.d[] f323086d = {null};

    /* renamed from: e */
    public final sy1.b[] f323087e = {null};

    /* renamed from: f */
    public final rj.j f323088f = new mn0.i(500);

    /* renamed from: g */
    public final rj.j f323089g = new mn0.i(1000);

    /* renamed from: h */
    public boolean f323090h = false;

    /* renamed from: i */
    public int f323091i = -1;

    public static e Hb() {
        return (e) n0.c(e.class);
    }

    public long Ba(b0 b0Var, long j16) {
        String strFa = Fa(b0Var, "", true);
        return x8.K0(strFa) ? j16 : x8.U(strFa, j16);
    }

    public String Ca(b0 b0Var, String str) {
        return Fa(b0Var, str, true);
    }

    public String Db(ur4.d dVar) {
        c1 c1Var = c1.f378898a;
        String strK = c1Var.k(dVar);
        String str = z.f182616a;
        return c1Var.m(dVar) == 0 ? Ia(dVar.j(), strK) : c1Var.k(dVar);
    }

    public final String Fa(b0 b0Var, String str, boolean z16) {
        return Ka(b0Var == null ? null : b0Var.name(), str, z16);
    }

    public String Ia(String str, String str2) {
        String str3 = z.f182616a;
        return Ka(str, str2, true);
    }

    public long Jb() {
        sy1.b bVarHb = hb();
        bVarHb.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Cursor cursorJ = null;
        long j16 = 0;
        try {
            try {
                cursorJ = bVarHb.f359541d.j("SELECT count(*) FROM ExptKeyMapId", null);
                if (cursorJ != null && cursorJ.moveToFirst()) {
                    j16 = cursorJ.getLong(0);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.ExptKeyMapIdStorage", "get key count error [%s]", e16.toString());
                if (cursorJ != null) {
                }
            }
            if (cursorJ != null) {
                cursorJ.close();
            }
            m2.j("MicroMsg.ExptKeyMapIdStorage", "get key count[%d] cost[%d]", Long.valueOf(j16), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            return j16;
        } catch (Throwable th6) {
            if (cursorJ != null) {
                cursorJ.close();
            }
            throw th6;
        }
    }

    public void Jc(int i16) {
        j1.d().g(new m(i16));
    }

    public final String Ka(String str, String str2, boolean z16) {
        HashMap mapB;
        String str3 = str;
        qy1.d.g();
        if (qy1.d.n()) {
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (str3 == null) {
                return str2;
            }
            if (da()) {
                return qy1.d.g().a(str3, str2, z16, true);
            }
            try {
                qy1.a aVarC = qy1.b.f().c(str3);
                int iRa = Ra(str);
                qy1.e eVarA = qy1.f.a(aVarC, iRa > 0 ? cb(iRa) : null);
                if (eVarA != null && (mapB = eVarA.B()) != null && mapB.size() > 0) {
                    String str4 = (String) mapB.get(str3);
                    if (!x8.K0(str4) && (z16 & eVarA.n0())) {
                        XExptClientRptStruct xExptClientRptStruct = new XExptClientRptStruct(eVarA.L(str3, str4));
                        xExptClientRptStruct.d();
                        lc(xExptClientRptStruct);
                    }
                    if (str.length() > 25) {
                        str3 = String.format(Locale.ENGLISH, "%d~%s@%x", Integer.valueOf(str.length()), str3.substring(str.length() - 10), Integer.valueOf(str.hashCode()));
                    }
                    m2.j("MicroMsg.ExptService", "V2GetExpt result[%s] exptId[%d] key[%s] defStr[%s] cost[%d]", str4, Integer.valueOf(eVarA.e0()), str3, str2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    return !x8.K0(str4) ? str4 : str2;
                }
                return str2;
            } catch (Throwable th6) {
                m2.n("MicroMsg.ExptService", th6, "Fail to query value, return default value '%s' instead.", str2);
                return str2;
            }
        }
        boolean z18 = x8.f182599a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (str3 == null) {
            return str2;
        }
        PString pString = new PString();
        int iB = qy1.b.f().b(str3, str2, pString);
        String str5 = str.length() > 25 ? String.format(Locale.ENGLISH, "%d~%s@%x", Integer.valueOf(str.length()), str3.substring(str.length() - 10), Integer.valueOf(str.hashCode())) : str3;
        if (iB > 0) {
            hw1.a.a().getClass();
            if (iB < 0) {
                m2.e("MicroMsg.ExptIdCount", "exptid err  less than  0 :  [%d]", Integer.valueOf(iB));
            } else {
                if (hw1.b.f265394b == null) {
                    hw1.b.f265394b = new hw1.b();
                }
                hw1.b bVar = hw1.b.f265394b;
                bVar.getClass();
                if (iB < 0) {
                    m2.e("MicroMsg.ExptIdMMKV", "exptid or exptidcount less than 0 [%d] [%d] ", Integer.valueOf(iB), 1);
                } else if (iB >= 0) {
                    r4 r4VarA = bVar.a();
                    if (r4VarA == null) {
                        m2.e("MicroMsg.ExptIdMMKV", "get mmkv is null!, err", null);
                    } else {
                        int iM = r4VarA.m(String.valueOf(iB));
                        if (iM == 0) {
                            r4VarA.putInt(String.valueOf(iB), 1);
                        } else {
                            r4VarA.putInt(String.valueOf(iB), iM + 1);
                        }
                        m2.j("MicroMsg.ExptIdMMKV", "exptid  count  [%d] [%d]", Integer.valueOf(iB), Integer.valueOf(iM + 1));
                    }
                }
            }
            m2.j("MicroMsg.ExptService", "result[%s, %d] key[%s] def[%s] cost[%d]", pString.value, Integer.valueOf(iB), str5, str2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
            return pString.value;
        }
        if (da()) {
            sy1.c.b().getClass();
            String strJ = qy1.d.g().j(str3, str2, z16, true);
            m2.j("MicroMsg.ExptService", "result[%s] key[%s] def[%s] cost[%d]", strJ, str5, str2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
            return strJ;
        }
        try {
            int iRa2 = Ra(str);
            XExptClientRptStruct xExptClientRptStruct2 = new XExptClientRptStruct();
            PBool pBool = new PBool();
            HashMap mapMa = Ma(iRa2, true, xExptClientRptStruct2, pBool);
            if (mapMa != null && mapMa.size() > 0) {
                String str6 = (String) mapMa.get(str3);
                if (!x8.K0(str6) && pBool.value && z16) {
                    xExptClientRptStruct2.f60166i = xExptClientRptStruct2.b("ExptKey", str3, true);
                    xExptClientRptStruct2.f60167j = xExptClientRptStruct2.b("ExptVal", str6, false);
                    xExptClientRptStruct2.d();
                    lc(xExptClientRptStruct2);
                }
                m2.j("MicroMsg.ExptService", "result[%s] exptId[%d] key[%s] defStr[%s] cost[%d]", str6, Integer.valueOf(iRa2), str5, str2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
                return !x8.K0(str6) ? str6 : str2;
            }
            return str2;
        } catch (Throwable th7) {
            m2.n("MicroMsg.ExptService", th7, "Fail to query value, return default value '%s' instead.", str2);
            return str2;
        }
    }

    public HashMap Ma(int i16, boolean z16, XExptClientRptStruct xExptClientRptStruct, PBool pBool) throws Throwable {
        HashMap mapB = null;
        if (i16 <= 0) {
            return null;
        }
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
        qy1.c cVarCb = cb(i16);
        if (cVarCb == null || x8.K0(cVarCb.field_exptContent)) {
            m2.s("MicroMsg.ExptService", "expt item is null or expt content is null.", null);
        } else if (!z16 || cVarCb.G0()) {
            mapB = cVarCb.B();
            if (cVarCb.n0()) {
                pBool.value = true;
                if (xExptClientRptStruct != null) {
                    xExptClientRptStruct.f60161d = cVarCb.field_exptId;
                    xExptClientRptStruct.f60162e = cVarCb.field_groupId;
                    xExptClientRptStruct.f60163f = cVarCb.field_exptSeq;
                    xExptClientRptStruct.f60164g = cVarCb.field_startTime;
                    xExptClientRptStruct.f60165h = cVarCb.field_endTime;
                    xExptClientRptStruct.f60168k = cVarCb.field_bucketSrc;
                }
            }
        } else {
            m2.s("MicroMsg.ExptService", "expt time is invalid time[%d %d] seq[%d]", Long.valueOf(cVarCb.field_startTime), Long.valueOf(cVarCb.field_endTime), Integer.valueOf(cVarCb.field_exptSeq));
        }
        SystemClock.elapsedRealtime();
        return mapB;
    }

    public int Mb() {
        if (this.f323091i == -1) {
            this.f323091i = r4.G().getInt("expt_debug_hit_exptid", 0);
        }
        return this.f323091i;
    }

    public void Mc(int i16) {
        ((t0) t0.f344539d).h(new d(this, i16), "get_expt_app");
    }

    public boolean Na(b0 b0Var, boolean z16) {
        String strFa = Fa(b0Var, "", true);
        return x8.K0(strFa) ? z16 : x8.O(strFa, z16 ? 1 : 0) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:510:0x0234 A[PHI: r27 r28 r30 r31
  0x0234: PHI (r27v18 int) = (r27v19 int), (r27v21 int) binds: [B:509:0x0232, B:500:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r28v22 java.util.HashSet) = (r28v23 java.util.HashSet), (r28v26 java.util.HashSet) binds: [B:509:0x0232, B:500:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r30v10 java.lang.Integer) = (r30v11 java.lang.Integer), (r30v14 java.lang.Integer) binds: [B:509:0x0232, B:500:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r31v10 java.util.LinkedList) = (r31v11 java.util.LinkedList), (r31v13 java.util.LinkedList) binds: [B:509:0x0232, B:500:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:515:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0587 A[PHI: r11 r20
  0x0587: PHI (r11v4 int) = (r11v7 int), (r11v9 int) binds: [B:650:0x0585, B:640:0x0564] A[DONT_GENERATE, DONT_INLINE]
  0x0587: PHI (r20v2 java.lang.String) = (r20v3 java.lang.String), (r20v6 java.lang.String) binds: [B:650:0x0585, B:640:0x0564] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:655:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0639 A[PHI: r13 r21
  0x0639: PHI (r13v11 int) = (r13v12 int), (r13v14 int) binds: [B:682:0x0637, B:673:0x0619] A[DONT_GENERATE, DONT_INLINE]
  0x0639: PHI (r21v3 oy1.e) = (r21v4 oy1.e), (r21v6 oy1.e) binds: [B:682:0x0637, B:673:0x0619] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:687:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0761 A[LOOP:6: B:720:0x075b->B:722:0x0761, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x07cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:736:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:750:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0846  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Nc(int r45, java.util.List r46, java.util.List r47, java.util.List r48) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oy1.e.Nc(int, java.util.List, java.util.List, java.util.List):void");
    }

    public float Pa(ur4.d dVar) {
        c1 c1Var = c1.f378898a;
        float fE = c1Var.e(dVar);
        String str = z.f182616a;
        return c1Var.m(dVar) == 0 ? x8.K(Ia(dVar.j(), null), fE) : c1Var.e(dVar);
    }

    public void Qb(qy1.c cVar, boolean z16) {
        if (cVar != null && cVar.F0()) {
            if (cVar.field_subType == 1) {
                e eVarHb = Hb();
                String strJ0 = cVar.J0();
                boolean zI0 = cVar.I0();
                eVarHb.getClass();
                m2.j("MicroMsg.ExptService.Write", "notify session config json[%b] needReport[%b] isDel[%b]", Boolean.valueOf(x8.K0(strJ0)), Boolean.valueOf(zI0), Boolean.FALSE);
                SessionConfigChangeEvent sessionConfigChangeEvent = new SessionConfigChangeEvent();
                st stVar = sessionConfigChangeEvent.f52100g;
                stVar.f214124a = strJ0;
                stVar.f214126c = Boolean.valueOf(x8.K0(strJ0));
                stVar.f214125b = Boolean.valueOf(zI0);
                sessionConfigChangeEvent.e();
            }
            if (cVar.field_subType == 2) {
                e eVarHb2 = Hb();
                String strJ02 = cVar.J0();
                eVarHb2.getClass();
                Boolean boolValueOf = Boolean.valueOf(x8.K0(strJ02));
                Boolean bool = Boolean.FALSE;
                m2.j("MicroMsg.ExptService.Write", "notify session uba config json[%b] isDel[%b]", boolValueOf, bool);
                SessionUBAConfigChangeEvent sessionUBAConfigChangeEvent = new SessionUBAConfigChangeEvent();
                wt wtVar = sessionUBAConfigChangeEvent.f52104g;
                wtVar.f214498a = strJ02;
                wtVar.f214499b = bool;
                sessionUBAConfigChangeEvent.e();
            }
            if (cVar.field_subType == 3) {
                e eVarHb3 = Hb();
                HashMap map = cVar.H;
                long jU = 0;
                if (map != null && map.size() > 0) {
                    jU = x8.U((String) cVar.H.get("jsoncfg_param_" + cVar.field_exptId + "_sessionpageid"), 0L);
                }
                String strJ03 = cVar.J0();
                boolean zI02 = cVar.I0();
                eVarHb3.getClass();
                Long lValueOf = Long.valueOf(jU);
                Boolean boolValueOf2 = Boolean.valueOf(zI02);
                Boolean bool2 = Boolean.FALSE;
                m2.j("MicroMsg.ExptService.Write", "notify session page config sessionPageId [%d] json[%s] needReport[%b] isDel[%b]", lValueOf, strJ03, boolValueOf2, bool2);
                SessionPageConfigChangeEvent sessionPageConfigChangeEvent = new SessionPageConfigChangeEvent();
                vt vtVar = sessionPageConfigChangeEvent.f52103g;
                vtVar.f214402a = jU;
                vtVar.f214403b = strJ03;
                vtVar.f214405d = bool2;
                vtVar.f214406e = Boolean.valueOf(zI02);
                vtVar.f214404c = new ArrayList();
                vtVar.f214407f = 1;
                sessionPageConfigChangeEvent.e();
            }
            if (cVar.field_subType == 4) {
                e eVarHb4 = Hb();
                long j16 = cVar.field_exptId;
                String strJ04 = cVar.J0();
                eVarHb4.getClass();
                m2.j("MicroMsg.ExptService.Write", "notify session view black list config sessionPageId [%d] json[%s] isDel[%b]", Long.valueOf(j16), strJ04, Boolean.valueOf(z16));
                SessionViewBlackListChangeEvent sessionViewBlackListChangeEvent = new SessionViewBlackListChangeEvent();
                sessionViewBlackListChangeEvent.f52105g.getClass();
                sessionViewBlackListChangeEvent.e();
            }
            if (cVar.field_subType == 5) {
                e eVarHb5 = Hb();
                long j17 = cVar.field_exptId;
                String strJ05 = cVar.J0();
                eVarHb5.getClass();
                m2.j("MicroMsg.ExptService.Write", "notify session edge script config sessionPageId [%d] json[%s] isDel[%b]", Long.valueOf(j17), strJ05, Boolean.valueOf(z16));
                SessionEdgeScriptChangeEvent sessionEdgeScriptChangeEvent = new SessionEdgeScriptChangeEvent();
                Boolean boolValueOf3 = Boolean.valueOf(z16);
                tt ttVar = sessionEdgeScriptChangeEvent.f52101g;
                ttVar.f214184c = boolValueOf3;
                ttVar.f214183b = strJ05;
                ttVar.f214182a = j17;
                sessionEdgeScriptChangeEvent.e();
            }
            if (cVar.field_subType == 6) {
                e eVarHb6 = Hb();
                long j18 = cVar.field_exptId;
                String strJ06 = cVar.J0();
                eVarHb6.getClass();
                m2.j("MicroMsg.ExptService.Write", "notify session edge sql config sessionPageId [%d] json[%s] isDel[%b]", Long.valueOf(j18), strJ06, Boolean.valueOf(z16));
                SessionEdgeSqlChangeEvent sessionEdgeSqlChangeEvent = new SessionEdgeSqlChangeEvent();
                Boolean boolValueOf4 = Boolean.valueOf(z16);
                ut utVar = sessionEdgeSqlChangeEvent.f52102g;
                utVar.f214295c = boolValueOf4;
                utVar.f214294b = strJ06;
                utVar.f214293a = j18;
                sessionEdgeSqlChangeEvent.e();
            }
        }
    }

    public int Ra(String str) {
        rj.j jVar = this.f323089g;
        Integer num = (Integer) ((on0.f) jVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        sy1.b bVarHb = hb();
        bVarHb.getClass();
        int i16 = -1;
        Cursor cursorL = null;
        try {
            try {
                cursorL = bVarHb.f359541d.l("ExptKeyMapId", new String[]{"exptId"}, "exptKey=?", new String[]{str}, null, null, null);
                if (cursorL != null && cursorL.moveToFirst()) {
                    i16 = cursorL.getInt(0);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.ExptKeyMapIdStorage", "get expt id [%s] [%s]", str, e16.toString());
                if (cursorL != null) {
                }
            }
            if (cursorL != null) {
                cursorL.close();
            }
            ((on0.f) jVar).put(str, Integer.valueOf(i16));
            return i16;
        } catch (Throwable th6) {
            if (cursorL != null) {
                cursorL.close();
            }
            throw th6;
        }
    }

    public void Rb(String str) throws Throwable {
        if (x8.K0(str)) {
            m2.s("MicroMsg.ExptService", "receive expt xml but content is null", null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        qy1.c cVar = new qy1.c();
        if (cVar.y0(str)) {
            if (cVar.field_exptId == 0) {
                g0.INSTANCE.idkeyStat(863L, 9L, 1L, false);
                try {
                    hc(new JSONObject(str).optInt("TryGetTime"));
                    this.f323090h = true;
                } catch (Exception e16) {
                    m2.n("MicroMsg.ExptService", e16, "on get xml msg reset get expt time error [%s]", e16.toString());
                }
                ic(false);
                Mc(4);
                m2.j("MicroMsg.ExptService", "rece xml to get expt app", null);
                return;
            }
            if (cVar.field_exptSeq < 0) {
                g0.INSTANCE.idkeyStat(863L, 3L, 1L, false);
                linkedList.add(Integer.valueOf(cVar.field_exptId));
            } else {
                g0.INSTANCE.idkeyStat(863L, 4L, 1L, false);
                linkedList2.add(cVar);
            }
        }
        Nc(0, linkedList, linkedList2, null);
        mc(cVar, null);
        m2.j("MicroMsg.ExptService.Write", "received expt xml [%s] ", str);
    }

    public boolean Sa(b0 b0Var, PInt pInt, PInt pInt2) {
        qy1.c cVarCb;
        if (pInt == null || pInt2 == null) {
            return false;
        }
        if (da()) {
            return qy1.d.g().b(b0Var.name(), pInt, pInt2);
        }
        int iRa = Ra(b0Var.name());
        if (iRa <= 0 || (cVarCb = cb(iRa)) == null) {
            return false;
        }
        pInt.value = cVarCb.field_exptId;
        pInt2.value = cVarCb.field_groupId;
        return true;
    }

    public int Ta(ur4.d dVar) {
        c1 c1Var = c1.f378898a;
        int iG = c1Var.g(dVar);
        String str = z.f182616a;
        return c1Var.m(dVar) == 0 ? x8.O(Ia(dVar.j(), null), iG) : c1Var.g(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Vc(int r17, java.util.List r18, java.util.List r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oy1.e.Vc(int, java.util.List, java.util.List):void");
    }

    public void Zb(HashSet hashSet, HashSet hashSet2) {
        int i16;
        HashMap mapB;
        HashMap mapB2;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i17 = 0;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            i16 = 0;
            while (it.hasNext()) {
                qy1.c cVar = (qy1.c) it.next();
                if (cVar != null && (mapB2 = cVar.B()) != null) {
                    for (String str : mapB2.keySet()) {
                        ConfigUpdatedEvent configUpdatedEvent = new ConfigUpdatedEvent();
                        configUpdatedEvent.f51420g.f213570a = str;
                        configUpdatedEvent.e();
                        i16++;
                    }
                }
            }
        } else {
            i16 = 0;
        }
        if (hashSet2 != null) {
            Iterator it5 = hashSet2.iterator();
            while (it5.hasNext()) {
                qy1.a aVar = (qy1.a) it5.next();
                if (aVar != null && (mapB = aVar.B()) != null) {
                    for (String str2 : mapB.keySet()) {
                        ConfigUpdatedEvent configUpdatedEvent2 = new ConfigUpdatedEvent();
                        configUpdatedEvent2.f51420g.f213570a = str2;
                        configUpdatedEvent2.e();
                        i17++;
                    }
                }
            }
        }
        m2.j("MicroMsg.ExptService.Write", "notifyExptChange cost[%d] notifyExptCount[%d] notifyExptAppCount[%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public final void aa(int i16) {
        if (!j1.a()) {
            m2.s("MicroMsg.ExptService", "account is not ready, don't get expt config", null);
            return;
        }
        if (!a3.q()) {
            m2.s("MicroMsg.ExptService", "it is not mm process, why you call update expt?", null);
            return;
        }
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_GET_EXPT_LAST_TIME_SEC_INT, 0)).intValue();
        int iIntValue2 = ((Integer) j1.u().d().m(y2.USERINFO_GET_EXPT_INTERVAL_SEC_INT, 86400)).intValue();
        if (iIntValue2 <= 3600) {
            m2.s("MicroMsg.ExptService", "interval is less than 1 hour, something warn here!!!", null);
            iIntValue2 = 3600;
        }
        if (x8.H1(iIntValue) >= iIntValue2) {
            Jc(i16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0089  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public qy1.c cb(int r15) throws java.lang.Throwable {
        /*
            r14 = this;
            rj.j r0 = r14.f323088f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            r2 = r0
            on0.f r2 = (on0.f) r2
            java.lang.Object r1 = r2.get(r1)
            qy1.c r1 = (qy1.c) r1
            if (r1 == 0) goto L12
            return r1
        L12:
            sy1.d r1 = r14.vb()
            r1.getClass()
            r2 = 0
            r3 = 1
            r4 = 0
            ht4.i0 r5 = r1.f359546d     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.lang.String r6 = "ExptItem"
            r7 = 0
            java.lang.String r8 = "exptId=?"
            java.lang.String[] r9 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            r1.<init>()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            r1.append(r15)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.lang.String r10 = ""
            r1.append(r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            r9[r2] = r1     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            r10 = 0
            r11 = 0
            r12 = 0
            android.database.Cursor r1 = r5.l(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            if (r1 == 0) goto L58
            boolean r5 = r1.moveToFirst()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L85
            if (r5 == 0) goto L58
            qy1.c r5 = new qy1.c     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L85
            r5.<init>()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L85
            r5.convertFrom(r1)     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L85
            r4 = r5
            goto L58
        L51:
            r4 = move-exception
            goto L64
        L53:
            r5 = move-exception
            r13 = r5
            r5 = r4
            r4 = r13
            goto L64
        L58:
            if (r1 == 0) goto L79
            r1.close()
            goto L79
        L5e:
            r15 = move-exception
            goto L87
        L60:
            r1 = move-exception
            r5 = r4
            r4 = r1
            r1 = r5
        L64:
            java.lang.String r6 = "MicroMsg.ExptStorage"
            java.lang.String r7 = "get expt error [%s]"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L85
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L85
            r3[r2] = r4     // Catch: java.lang.Throwable -> L85
            com.tencent.mm.sdk.platformtools.m2.e(r6, r7, r3)     // Catch: java.lang.Throwable -> L85
            if (r1 == 0) goto L78
            r1.close()
        L78:
            r4 = r5
        L79:
            if (r4 == 0) goto L84
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            on0.f r0 = (on0.f) r0
            r0.put(r15, r4)
        L84:
            return r4
        L85:
            r15 = move-exception
            r4 = r1
        L87:
            if (r4 == 0) goto L8c
            r4.close()
        L8c:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: oy1.e.cb(int):qy1.c");
    }

    public final boolean da() {
        return (j1.h() && j1.a()) ? false : true;
    }

    public void fa(List list, List list2, List list3) {
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qy1.c cVar = (qy1.c) it.next();
                if (cVar != null) {
                    if (cVar.field_exptType == 10) {
                        gl4.n nVar = new gl4.n();
                        nVar.f254287a = cVar.field_exptId;
                        nVar.f254289c = cVar.field_startTime;
                        nVar.f254290d = cVar.field_endTime;
                        nVar.f254288b = cVar.field_exptSeq;
                        nVar.f254291e = cVar.B();
                        linkedList.add(nVar);
                    }
                }
            }
        }
        LinkedList linkedList2 = new LinkedList();
        if (list2 != null) {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                b8 b8Var = (b8) it5.next();
                o oVar = new o();
                oVar.f254292a = b8Var.f395360d;
                oVar.f254293b = b8Var.f395361e;
                linkedList2.add(oVar);
            }
        }
        gl4.k kVar = (gl4.k) ((gl4.i) n0.c(gl4.i.class));
        kVar.getClass();
        ((t0) t0.f344539d).h(new gl4.j(kVar, linkedList, linkedList2, list3), "cross_welab");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList ga() throws java.lang.Throwable {
        /*
            r8 = this;
            sy1.d r0 = r8.vb()
            r0.getClass()
            java.lang.String r1 = "select exptId from ExptItem ORDER BY exptId ASC"
            r2 = 0
            r3 = 0
            ht4.i0 r0 = r0.f359546d     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            android.database.Cursor r0 = r0.j(r1, r3)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            if (r0 == 0) goto L34
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L57
            r1.<init>()     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L57
        L19:
            boolean r3 = r0.moveToNext()     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L57
            if (r3 == 0) goto L2b
            int r3 = r0.getInt(r2)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L57
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L57
            r1.add(r3)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L57
            goto L19
        L2b:
            r3 = r1
            goto L34
        L2d:
            r3 = move-exception
            goto L40
        L2f:
            r1 = move-exception
            r7 = r3
            r3 = r1
            r1 = r7
            goto L40
        L34:
            if (r0 == 0) goto L56
            r0.close()
            goto L56
        L3a:
            r0 = move-exception
            goto L5a
        L3c:
            r0 = move-exception
            r1 = r3
            r3 = r0
            r0 = r1
        L40:
            java.lang.String r4 = "MicroMsg.ExptStorage"
            java.lang.String r5 = "get all expt id error[%s]"
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L57
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L57
            r6[r2] = r3     // Catch: java.lang.Throwable -> L57
            com.tencent.mm.sdk.platformtools.m2.e(r4, r5, r6)     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L55
            r0.close()
        L55:
            r3 = r1
        L56:
            return r3
        L57:
            r1 = move-exception
            r3 = r0
            r0 = r1
        L5a:
            if (r3 == 0) goto L5f
            r3.close()
        L5f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oy1.e.ga():java.util.ArrayList");
    }

    public final synchronized void gc() {
        ((on0.f) this.f323088f).clear();
        ((on0.f) this.f323089g).clear();
    }

    public final sy1.b hb() {
        sy1.b[] bVarArr = this.f323087e;
        if (bVarArr[0] == null) {
            synchronized (bVarArr) {
                sy1.b[] bVarArr2 = this.f323087e;
                if (bVarArr2[0] == null) {
                    bVarArr2[0] = new sy1.b(((gw1.l) n0.c(gw1.l.class)).aa());
                }
            }
        }
        return this.f323087e[0];
    }

    public final void hc(int i16) {
        if (i16 <= 0) {
            i16 = 1;
        }
        v vVar = new v(j1.b().h());
        int iAbs = (int) Math.abs(vVar.longValue() % i16);
        int iI1 = (((int) x8.i1()) + (iAbs * 60)) - 86400;
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_GET_EXPT_LAST_TIME_SEC_INT;
        int iIntValue = ((Integer) r2VarD.m(y2Var, 0)).intValue();
        int iMin = Math.min(iIntValue, iI1);
        j1.u().d().x(y2Var, Integer.valueOf(iMin));
        m2.j("MicroMsg.ExptService.Write", "reset get expt time tryGetTime[%d] uin[%d] hashTime[%d] needUpdateTime[%d] lastTime[%d] fixLastUpdateTime[%d]", Integer.valueOf(i16), Long.valueOf(vVar.longValue()), Integer.valueOf(iAbs), Integer.valueOf(iI1), Integer.valueOf(iIntValue), Integer.valueOf(iMin));
    }

    public void ic(boolean z16) {
        j1.u().d().x(y2.USERINFO_NEXT_GET_EXPT_APP_IS_INCREMENT_BOOLEAN, Boolean.valueOf(z16));
        if (z16) {
            ql3.f.INSTANCE.idkeyStat(863L, 168L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(863L, 169L, 1L, false);
        }
        m2.o("MicroMsg.ExptService", "set next get exptapp isIncrement [%b]", Boolean.valueOf(z16));
    }

    public long lb(ur4.d dVar) {
        c1 c1Var = c1.f378898a;
        long j16 = c1Var.j(dVar);
        String str = z.f182616a;
        return c1Var.m(dVar) == 0 ? x8.U(Ia(dVar.j(), null), j16) : c1Var.j(dVar);
    }

    public final void lc(XExptClientRptStruct xExptClientRptStruct) {
        String str = z.f182616a;
        if (vs4.c.a() && Mb() > 0 && xExptClientRptStruct.f60161d == Mb()) {
            ((t0) t0.f344539d).B(new b(this, xExptClientRptStruct));
        }
    }

    public float ma(b0 b0Var, float f16) {
        String strFa = Fa(b0Var, "", true);
        return x8.K0(strFa) ? f16 : x8.K(strFa, f16);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mc(qy1.c r4, qy1.a r5) {
        /*
            r3 = this;
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = vs4.c.a()
            if (r0 == 0) goto L5f
            if (r4 == 0) goto Lf
            java.util.HashMap r0 = r4.B()
            goto L13
        Lf:
            java.util.HashMap r0 = r5.B()
        L13:
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = ""
            if (r4 == 0) goto L2c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r4 = r4.field_exptId
            r5.append(r4)
            r5.append(r2)
            java.lang.String r4 = r5.toString()
            goto L3d
        L2c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r5 = r5.f340896d
            r4.append(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
        L3d:
            r5 = 0
            r1[r5] = r4
            r4 = 1
            if (r0 == 0) goto L4a
            int r5 = r0.size()
            if (r5 != r4) goto L4a
            goto L4b
        L4a:
            r0 = r2
        L4b:
            r1[r4] = r0
            java.lang.String r4 = "Receive expt : %s %s"
            java.lang.String r4 = java.lang.String.format(r4, r1)
            rd5.u0 r5 = rd5.t0.f344539d
            oy1.a r0 = new oy1.a
            r0.<init>(r3, r4)
            rd5.t0 r5 = (rd5.t0) r5
            r5.B(r0)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oy1.e.mc(qy1.c, qy1.a):void");
    }

    public int ob(b0 b0Var, int i16) {
        String strFa = Fa(b0Var, "", false);
        return x8.K0(strFa) ? i16 : x8.O(strFa, i16);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.ExptService", "onAccountRelease", null);
        gc();
        ((t0) t0.f344539d).A("manual_get_expt");
        HashMap map = ry1.a.f350660a;
        m2.j("MicroMsg.ExptServiceShell", "destroy", null);
        ry1.a.f350661b.dead();
        ry1.a.f350660a.clear();
    }

    public void qc(Context context, Intent intent) {
        intent.setClass(context, ExptAppDebugUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/expt/model/ExptService", "showExptAppUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/expt/model/ExptService", "showExptAppUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public int sa(b0 b0Var, int i16) {
        String strFa = Fa(b0Var, "", true);
        return x8.K0(strFa) ? i16 : x8.O(strFa, i16);
    }

    public boolean sb(b0 b0Var, boolean z16) {
        String strFa = Fa(b0Var, "", false);
        return x8.K0(strFa) ? z16 : x8.O(strFa, z16 ? 1 : 0) != 0;
    }

    public final sy1.d vb() {
        sy1.d[] dVarArr = this.f323086d;
        if (dVarArr[0] == null) {
            synchronized (dVarArr) {
                sy1.d[] dVarArr2 = this.f323086d;
                if (dVarArr2[0] == null) {
                    dVarArr2[0] = new sy1.d(((gw1.l) n0.c(gw1.l.class)).aa());
                }
            }
        }
        return this.f323086d[0];
    }

    public int ya(b0 b0Var, y yVar, int i16) {
        return sa(b0Var, ((Integer) c1.f378898a.d(yVar, Integer.valueOf(i16))).intValue());
    }

    public void yc(Context context, Intent intent) {
        intent.setClass(context, ExptDebugUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/expt/model/ExptService", "showExptUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/expt/model/ExptService", "showExptUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
