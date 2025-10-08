package dw0;

import android.content.ContentValues;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.autogen.events.VoiceMsgDownloadFinishEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.support.CancellationSignal;
import dl.o00;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nt0.g9;
import nt0.w1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class x0 {

    /* renamed from: a */
    public static final HashMap f216760a = new HashMap();

    /* renamed from: b */
    public static volatile HashMap f216761b = new HashMap();

    /* renamed from: c */
    public static volatile HashMap f216762c = new HashMap();

    /* renamed from: d */
    public static volatile HashMap f216763d = new HashMap();

    public static boolean a(i8 i8Var, String str) {
        if (str == null) {
            return false;
        }
        w0 w0VarJ = j(str);
        if (w0VarJ == null) {
            return true;
        }
        if (w0VarJ.f216737e != 0) {
            ((u1) ((i3) j1.s(i3.class))).Ka().O0(w0VarJ.f216735c, w0VarJ.f216737e);
        }
        return e(i8Var, str);
    }

    public static boolean b(String str) {
        if (str == null) {
            return false;
        }
        w0 w0VarJ = j(str);
        if (w0VarJ == null) {
            m2.j("MicroMsg.VoiceLogic", "cancel null record : ".concat(str), null);
            return true;
        }
        m2.j("MicroMsg.VoiceLogic", "cancel record : " + str + " LocalId:" + w0VarJ.f216745m, null);
        long j16 = w0VarJ.f216745m;
        boolean zE = e(j16 != 0 ? sn0.g0.ch(w0VarJ.f216735c, j16) : null, str);
        long j17 = w0VarJ.f216745m;
        if (j17 != 0) {
            sn0.g0.g7(w0VarJ.f216735c, j17);
        }
        return zE;
    }

    public static boolean c(String str) {
        w0 w0VarJ;
        int i16;
        if (str == null || (w0VarJ = j(str)) == null || (i16 = w0VarJ.f216747o) >= 250) {
            return false;
        }
        w0VarJ.f216747o = i16 + 1;
        w0VarJ.f216733a = 8192;
        return w(w0VarJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long d(dw0.w0 r35, boolean r36, int r37, java.lang.String r38, java.lang.String r39, com.tencent.mm.modelbase.p0 r40) {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dw0.x0.d(dw0.w0, boolean, int, java.lang.String, java.lang.String, com.tencent.mm.modelbase.p0):long");
    }

    public static boolean e(i8 i8Var, String str) {
        m2.j("MicroMsg.VoiceLogic", "deleteRecordFile() called with: fileName = [" + str + "]", null);
        if (x8.K0(str)) {
            return false;
        }
        r0.ga().e(str);
        r0.ga().e0(v55.p.a(i8Var, v55.w.f378993u), str);
        String strSb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8Var, str, false);
        if (x8.K0(strSb)) {
            return false;
        }
        z7 z7VarA = z7.a(strSb);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b);
    }

    public static int f(int i16, byte[] bArr, int i17, int i18) {
        int i19;
        if (bArr != null && bArr.length != 0) {
            if (i16 == 0) {
                i16 = bArr.hashCode() & 255;
                i19 = i16;
            } else {
                i19 = i16 & 255;
            }
            for (int i26 = 0; i26 < i18; i26++) {
                i16 += (bArr[i17 + i26] & i19) * 256;
            }
        }
        return i16;
    }

    public static String g(String str, String str2) {
        String strQ0 = g1.q0(w1.s(), str2);
        w0 w0Var = new w0();
        w0Var.f216734b = strQ0;
        w0Var.f216735c = str;
        w0Var.f216742j = System.currentTimeMillis() / 1000;
        w0Var.f216736d = strQ0;
        w0Var.f216743k = System.currentTimeMillis() / 1000;
        w0Var.f216741i = 1;
        w0Var.f216746n = w1.s();
        w0Var.f216733a = -1;
        if (!r0.ga().O0(w0Var)) {
            return null;
        }
        m2.j("MicroMsg.VoiceLogic", "startRecord insert voicestg success", null);
        return strQ0;
    }

    public static j h(i8 i8Var, String str) {
        g1 g1VarGa = r0.ga();
        g1VarGa.getClass();
        String strOb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).ob(i8Var, str, null, false);
        int iB = v0.b(strOb, true);
        Map map = g1VarGa.f216633e;
        if (iB == 0) {
            HashMap map2 = (HashMap) map;
            if (map2.get(strOb) == null) {
                map2.put(strOb, new a(strOb));
            }
            return (j) map2.get(strOb);
        }
        if (iB == 1) {
            HashMap map3 = (HashMap) g1VarGa.f216634f;
            if (map3.get(strOb) == null) {
                map3.put(strOb, new n0(strOb));
            }
            return (j) map3.get(strOb);
        }
        if (iB != 2) {
            HashMap map4 = (HashMap) map;
            if (map4.get(strOb) == null) {
                map4.put(strOb, new a(strOb));
            }
            return (j) map4.get(strOb);
        }
        HashMap map5 = (HashMap) g1VarGa.f216635g;
        if (map5.get(strOb) == null) {
            map5.put(strOb, new x(strOb));
        }
        return (j) map5.get(strOb);
    }

    public static j i(v55.p pVar, String str, String str2, boolean z16) {
        g1 g1VarGa = r0.ga();
        g1VarGa.getClass();
        String strDb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Db(pVar, str2, false, z16);
        int iO = x8.O(str, -1);
        if (iO == 1) {
            HashMap map = (HashMap) g1VarGa.f216634f;
            if (map.get(strDb) == null) {
                map.put(strDb, new n0(strDb));
            }
            return (j) map.get(strDb);
        }
        if (iO != 4) {
            HashMap map2 = (HashMap) g1VarGa.f216633e;
            if (map2.get(strDb) == null) {
                map2.put(strDb, new a(strDb));
            }
            return (j) map2.get(strDb);
        }
        HashMap map3 = (HashMap) g1VarGa.f216635g;
        if (map3.get(strDb) == null) {
            map3.put(strDb, new x(strDb));
        }
        return (j) map3.get(strDb);
    }

    public static w0 j(String str) {
        return r0.ga().t0(str);
    }

    public static i8 k(String str) {
        w0 w0VarJ;
        if (str == null || (w0VarJ = j(str)) == null) {
            return null;
        }
        return sn0.g0.ch(w0VarJ.f216735c, w0VarJ.f216745m);
    }

    public static List l(int i16, CancellationSignal cancellationSignal) {
        Cursor cursorQuery;
        xu4.a0 a0Var = r0.ga().f216632d;
        if (a0Var != null) {
            cursorQuery = a0Var.r().query(false, "voiceinfo", new String[]{"FileName", "MsgLocalId", "MsgId"}, "MsgTalker IS NULL", new String[0], null, null, null, i16 + "", cancellationSignal);
        } else {
            cursorQuery = null;
        }
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        do {
            w0 w0Var = new w0();
            w0Var.f216734b = cursorQuery.getString(0);
            w0Var.f216745m = cursorQuery.getLong(1);
            w0Var.f216737e = cursorQuery.getLong(2);
            arrayList.add(w0Var);
        } while (cursorQuery.moveToNext());
        cursorQuery.close();
        return arrayList;
    }

    public static float m(long j16) {
        float f16 = j16 / 1000.0f;
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        if (f16 > 60.0f) {
            f16 = 60.0f;
        }
        return Math.round(f16);
    }

    public static boolean n(i8 i8Var) {
        if (i8Var == null || !i8Var.e3()) {
            return false;
        }
        return new u0(i8Var.j()).f216730c;
    }

    public static boolean o(i8 i8Var) {
        return i8Var != null && i8Var.e3() && i8Var.J0() != 1 && new u0(i8Var.j()).f216729b == 0;
    }

    public static boolean p(String str) {
        w0 w0VarJ;
        if (str == null || (w0VarJ = j(str)) == null) {
            return false;
        }
        w0VarJ.f216741i = 8;
        w0VarJ.f216740h = v0.c(null, str);
        w0VarJ.f216733a = 96;
        return w(w0VarJ);
    }

    public static void q(i8 i8Var) {
        i8 i8VarCh;
        if (i8Var == null || !i8Var.e3() || (i8VarCh = sn0.g0.ch(i8Var.V0(), i8Var.getMsgId())) == null || i8VarCh.getMsgId() != i8Var.getMsgId()) {
            return;
        }
        u0 u0Var = new u0(i8VarCh.j());
        if (u0Var.f216730c) {
            return;
        }
        u0Var.f216730c = true;
        i8Var.g1(u0Var.c());
        ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0023 A[PHI: r2
  0x0023: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v2 java.lang.String) binds: [B:37:0x0021, B:40:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String r(java.lang.String r7, java.lang.String r8, int r9) {
        /*
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r0 == 0) goto L11
            java.lang.String r0 = ""
            goto L2f
        L11:
            java.lang.String r0 = "amr_"
            boolean r2 = r8.startsWith(r0)
            if (r2 == 0) goto L1a
            goto L2f
        L1a:
            java.lang.String r2 = "spx_"
            boolean r3 = r8.startsWith(r2)
            if (r3 == 0) goto L25
        L23:
            r0 = r2
            goto L2f
        L25:
            java.lang.String r2 = "silk_"
            boolean r3 = r8.startsWith(r2)
            if (r3 == 0) goto L2f
            goto L23
        L2f:
            java.lang.String r7 = g(r7, r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 == 0) goto L3a
            return r1
        L3a:
            java.lang.Class<p53.t0> r0 = p53.t0.class
            bv4.m r2 = bv4.n0.c(r0)
            p53.t0 r2 = (p53.t0) r2
            v55.p r3 = v55.p.f378949j
            y40.b r2 = (y40.b) r2
            r4 = 0
            java.lang.String r8 = r2.vb(r3, r8, r4)
            bv4.m r0 = bv4.n0.c(r0)
            p53.t0 r0 = (p53.t0) r0
            y40.b r0 = (y40.b) r0
            r2 = 1
            java.lang.String r0 = r0.Db(r3, r7, r4, r2)
            long r3 = com.tencent.mm.vfs.w6.d(r8, r0, r4)
            r5 = 0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 >= 0) goto L63
            return r1
        L63:
            t(r7, r9, r2, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: dw0.x0.r(java.lang.String, java.lang.String, int):java.lang.String");
    }

    public static boolean s(String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 234L, 1L, false);
        if (str == null) {
            return false;
        }
        w0 w0VarJ = j(str);
        if (w0VarJ == null) {
            m2.e("MicroMsg.VoiceLogic", "Set error failed file:".concat(str), null);
            return false;
        }
        w0VarJ.f216741i = 98;
        w0VarJ.f216743k = System.currentTimeMillis() / 1000;
        w0VarJ.f216733a = km.f31538e;
        boolean zW = w(w0VarJ);
        m2.j("MicroMsg.VoiceLogic", "setError file:" + str + " msgid:" + w0VarJ.f216745m + " old stat:" + w0VarJ.f216741i, null);
        if (w0VarJ.f216745m == 0 || x8.K0(w0VarJ.f216735c)) {
            m2.e("MicroMsg.VoiceLogic", "setError failed msg id:" + w0VarJ.f216745m + " user:" + w0VarJ.f216735c, null);
            return zW;
        }
        i8 i8VarCh = sn0.g0.ch(w0VarJ.f216735c, w0VarJ.f216745m);
        if (i8VarCh == null) {
            m2.e("MicroMsg.VoiceLogic", "setError error, cannot get the msgInfo, create a default one", null);
            i8VarCh = new i8();
        }
        ql3.f.INSTANCE.idkeyStat(111L, 33L, 1L, true);
        i8VarCh.setMsgId(w0VarJ.f216745m);
        i8VarCh.C1(5);
        i8VarCh.G1(w0VarJ.f216735c);
        i8VarCh.g1(u0.d(w0VarJ.f216746n, Math.max(w0VarJ.f216744l, 0), true));
        i8VarCh.t1(i8VarCh.F & (-8193));
        ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
        VoiceMsgDownloadFinishEvent voiceMsgDownloadFinishEvent = new VoiceMsgDownloadFinishEvent();
        long msgId = i8VarCh.getMsgId();
        o00 o00Var = voiceMsgDownloadFinishEvent.f52277g;
        o00Var.f213730a = msgId;
        o00Var.f213731b = false;
        o00Var.f213732c = (w0VarJ.f216754v & 1) != 0;
        voiceMsgDownloadFinishEvent.b(Looper.getMainLooper());
        return zW;
    }

    public static boolean t(String str, int i16, int i17, i8 i8Var) {
        w0 w0VarJ;
        if (str == null || (w0VarJ = j(str)) == null) {
            return false;
        }
        int i18 = w0VarJ.f216741i;
        if (i18 != 97 && i18 != 98) {
            w0VarJ.f216741i = 3;
        }
        int iC = v0.c(null, str);
        w0VarJ.f216740h = iC;
        if (iC <= 0) {
            s(str);
            return false;
        }
        w0VarJ.f216743k = System.currentTimeMillis() / 1000;
        w0VarJ.f216744l = i16;
        w0VarJ.f216733a = 4197728;
        i8 i8Var2 = new i8();
        i8Var2.G1(w0VarJ.f216735c);
        i8Var2.setType(34);
        i8Var2.p1(1);
        if (!sn0.g0.U0.j()) {
            i8Var2.m1(str);
        }
        int i19 = w0VarJ.f216741i;
        if (i19 == 97) {
            i8Var2.C1(2);
            i8Var2.g1(u0.d(w0VarJ.f216746n, w0VarJ.f216744l, false));
        } else if (i19 == 98) {
            i8Var2.C1(5);
            i8Var2.g1(u0.d(w0VarJ.f216746n, -1L, true));
        } else {
            i8Var2.C1(1);
            i8Var2.g1(u0.d(w0VarJ.f216746n, w0VarJ.f216744l, false));
        }
        i8Var2.h1(g9.o(w0VarJ.f216735c));
        i8Var2.o3(i17);
        ((ti1.d1) on.a.f321068a).d(i8Var2);
        w0VarJ.f216745m = g9.x(i8Var2);
        w0VarJ.f216756x = i8Var2.V0();
        boolean zW = w(w0VarJ);
        if (zW && i8Var != null) {
            m73.b bVar = new m73.b();
            bVar.field_msgId = i8Var2.getMsgId();
            bVar.field_quotedMsgId = i8Var.getMsgId();
            bVar.field_quotedMsgSvrId = i8Var.P0();
            bVar.field_quotedMsgTalker = i8Var.V0();
            m2.j("MicroMsg.VoiceLogic", "insert voice msg result:%s msgQuoteId:%s", Boolean.valueOf(((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).ga().insert(bVar)), Long.valueOf(i8Var.getMsgId()));
        }
        ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).sb(i8Var2, str, false);
        HashMap map = f216760a;
        synchronized (map) {
            map.remove(str);
        }
        return zW;
    }

    public static int u(String str, int i16, com.tencent.mm.modelbase.p0 p0Var) {
        w0 w0VarJ;
        if (str == null || (w0VarJ = j(str)) == null) {
            return -1;
        }
        w0VarJ.f216739g = i16;
        w0VarJ.f216743k = System.currentTimeMillis() / 1000;
        w0VarJ.f216733a = 272;
        int i17 = w0VarJ.f216740h;
        int i18 = 0;
        if (i17 <= 0 || i16 < i17) {
            m2.j("MicroMsg.VoiceLogic", "updateRecv file:" + str + " newsize:" + i16 + " total:" + w0VarJ.f216740h + " status:" + w0VarJ.f216741i, null);
        } else {
            v(w0VarJ, p0Var);
            w0VarJ.f216741i = 99;
            w0VarJ.f216754v = 0;
            w0VarJ.f216733a = w0VarJ.f216733a | 64 | 1048576;
            m2.j("MicroMsg.VoiceLogic", "END!!! updateRecv  file:" + str + " newsize:" + i16 + " total:" + w0VarJ.f216740h + " status:" + w0VarJ.f216741i + " netTimes:" + w0VarJ.f216747o, null);
            r0.ga().e0(v55.p.f378949j, str);
            i18 = 1;
        }
        if (w(w0VarJ)) {
            return i18;
        }
        return -3;
    }

    public static boolean v(w0 w0Var, com.tencent.mm.modelbase.p0 p0Var) {
        try {
            w0Var.f216745m = (int) d(w0Var, true, 3, "", w0Var.f216749q, p0Var);
            w0Var.f216756x = w0Var.f216735c;
            w0Var.f216733a = w0Var.f216733a | 2048 | 4194304;
            return w(w0Var);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.VoiceLogic", "exception:%s", c4.c(e16));
            return false;
        }
    }

    public static boolean w(w0 w0Var) {
        if (w0Var == null || w0Var.f216733a == -1) {
            return false;
        }
        g1 g1VarGa = r0.ga();
        String str = w0Var.f216734b;
        g1VarGa.getClass();
        nh5.a.g(null, str.length() > 0);
        if (TextUtils.isEmpty(w0Var.f216756x)) {
            w0Var.f216756x = "";
            w0Var.f216733a |= 4194304;
        } else {
            sn0.p.a6(w0Var.f216745m, w0Var.f216756x);
        }
        ContentValues contentValuesB = w0Var.b();
        if (contentValuesB.size() <= 0) {
            m2.e("MicroMsg.VoiceStorage", "update failed, no values set", null);
            return false;
        }
        if (g1VarGa.f216632d.e("voiceinfo", contentValuesB, "FileName= ?", new String[]{str}) > 0) {
            g1VarGa.doNotify();
            return true;
        }
        m2.e("MicroMsg.VoiceStorage", "update failed, fileName:%s", str);
        return false;
    }

    public static boolean x(v55.p pVar, String str, String str2, byte[] bArr) {
        int iC = i(pVar, str, str2, true).c(bArr, bArr.length, 0);
        if (iC < 0) {
            m2.e("MicroMsg.VoiceLogic", "Write Failed File:" + str2 + " newOffset:" + iC + " voiceFormat:" + str, null);
            return false;
        }
        if (bArr.length == iC) {
            m2.j("MicroMsg.VoiceLogic", "writeVoiceFile file:[" + str2 + "] + buf:" + bArr.length + " voiceFormat:" + str, null);
            r0.ga().e0(pVar, str2);
            return true;
        }
        m2.e("MicroMsg.VoiceLogic", "Write File:" + str2 + " fileOff:" + iC + " bufLen:" + bArr.length + " voiceFormat:" + str, null);
        return false;
    }
}
