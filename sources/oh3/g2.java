package oh3;

import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordMsgNetSceneEvent;
import com.tencent.mm.autogen.events.UpdateFailedMsgIdEvent;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.autogen.events.WxFileIndexDirtyEvent;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import dl.gq;
import dl.sz;
import dl.uz;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import nt0.g9;
import nt0.s9;
import nt0.u6;
import org.xml.sax.SAXException;
import r53.i3;
import wq4.s95;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class g2 {

    /* renamed from: a */
    public static final rj.j f319701a = new mn0.i(32);

    /* JADX WARN: Removed duplicated region for block: B:124:0x014c A[Catch: Exception -> 0x018e, TRY_LEAVE, TryCatch #1 {Exception -> 0x018e, blocks: (B:97:0x00be, B:99:0x00e3, B:101:0x00ee, B:103:0x00f4, B:105:0x00fb, B:107:0x0107, B:109:0x0111, B:111:0x0117, B:113:0x0121, B:115:0x0127, B:117:0x012e, B:119:0x0136, B:122:0x0140, B:124:0x014c, B:136:0x0171, B:120:0x013b, B:128:0x0155, B:130:0x015d, B:132:0x0161, B:133:0x016b), top: B:146:0x00be, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.s95 A(java.lang.String r16) throws org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.g2.A(java.lang.String):wq4.s95");
    }

    public static String B() {
        return q7.b("record") + "/";
    }

    public static String C(String str, long j16) {
        String strB = B();
        String strD = D(str, j16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(B() + "record2/");
        sb6.append(strD);
        String string = sb6.toString();
        z7 z7VarA = z7.a(String.format("%s/%d/", string, Long.valueOf(j16)));
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            return string;
        }
        z7 z7VarA2 = z7.a(String.format("%s/%d/", strB, Long.valueOf(j16)));
        String str3 = z7VarA2.f199965f;
        if (str3 != null) {
            String strK2 = e8.k(str3, false, false);
            if (!str3.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA2, null);
        return z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false ? strB : string;
    }

    public static String D(String str, long j16) {
        return "sub" + (j16 / 50000);
    }

    public static void E(vq4.c cVar, zk0 zk0Var, int i16) {
        String str = zk0Var.W;
        if (w6.k(str)) {
            cVar.f385530f = str;
        } else {
            cVar.f385531g = i16;
        }
    }

    public static String F(String str) {
        return str + "_t";
    }

    public static String G(String str, String str2, long j16, long j17, int i16) throws IOException {
        if (x8.K0(str)) {
            return "";
        }
        String strW = w(F(str), i16);
        String strO = new r6(q(str2, j16, true), strW).o();
        String strTa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ta(v55.p.b(str2, j16, j17, 0L, "", v55.m.f378940m, v55.w.f378984i), strW, strO);
        q7.f(strTa, -1L, 3, false);
        return strTa;
    }

    public static String H(zk0 zk0Var, String str, long j16, int i16) {
        return zk0Var == null ? "" : G(zk0Var.T, str, j16, 0L, i16);
    }

    public static boolean I(String str, long j16, boolean z16, String str2) {
        if (!nt0.b2.M(str)) {
            return false;
        }
        RecordMsgNetSceneEvent recordMsgNetSceneEvent = new RecordMsgNetSceneEvent();
        gq gqVar = recordMsgNetSceneEvent.f52011g;
        gqVar.f212952a = j16;
        gqVar.f212953b = z16;
        if (str2 == null) {
            str2 = "";
        }
        gqVar.f212954c = str2;
        recordMsgNetSceneEvent.e();
        return true;
    }

    public static boolean J(List list, boolean z16) throws SAXException, IOException {
        Iterator it = list.iterator();
        boolean zJ = false;
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            int i16 = zk0Var.I;
            if (z16 && i16 == 17) {
                s95 s95VarA = A(zk0Var.Q1);
                if (s95VarA != null && (zJ = J(s95VarA.f409735f, z16))) {
                    return zJ;
                }
            } else if (!x8.K0(zk0Var.f416107s) || !x8.K0(zk0Var.f416085h) || !x8.K0(zk0Var.X1) || !x8.K0(zk0Var.U1)) {
                return true;
            }
        }
        return zJ;
    }

    public static boolean K(zk0 zk0Var, String str, long j16) {
        z7 z7VarA = z7.a(t(zk0Var, str, j16, 1));
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public static List L(long j16, String str, tl0 tl0Var) throws Throwable {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        if (tl0Var != null) {
            Iterator it = tl0Var.f410838f.iterator();
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                if (zk0Var.R > 26214400) {
                    ow.g gVar = new ow.g();
                    String str2 = zk0Var.V;
                    String strQ = w6.q(str2);
                    gVar.f322706f = str2;
                    gVar.f322707g = str;
                    gVar.f322705e = zk0Var.R;
                    gVar.f322704d = zk0Var.K;
                    if (!x8.K0(zk0Var.M)) {
                        strQ = zk0Var.M;
                    }
                    gVar.f322701a = strQ;
                    gVar.f322702b = zk0Var.f416111u;
                    gVar.f322703c = zk0Var.f416077d;
                    listSynchronizedList.add(gVar);
                }
            }
        }
        return listSynchronizedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    public static int M(String str, String str2, i8 i8Var, boolean z16) throws Throwable {
        int i16;
        String str3;
        String str4;
        i8 i8Var2 = i8Var;
        int i17 = -1;
        Object[] objArr = null;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "send record msg error, touser is null", null);
            return -1;
        }
        if (i8Var2 == null || x8.K0(i8Var.j())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "send record msg error, msginfo error", null);
            return -1;
        }
        ?? r142 = 1;
        if (1 == i8Var.S0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "send record msg error, msginfo is sending", null);
            return -1;
        }
        Iterator it = x8.P1(str.split(",")).iterator();
        while (it.hasNext()) {
            String str5 = (String) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", "send recordMsg, toUser[%s] msgId[%d], msgType[%d]", str5, Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i8Var.S0()));
            String strF = x2.f(3, str5, r142, g9.u(i8Var.j()));
            rn0.q qVarU = rn0.q.u(strF);
            if (qVarU == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "send record msg error, parse appmsg error", objArr);
                return i17;
            }
            s95 s95VarA = A(qVarU.f347428g0);
            if (s95VarA == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "send record msg error, parse record data error", objArr);
                return i17;
            }
            i8 i8Var3 = new i8();
            String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var2, i8Var.I0(), r142);
            if (!x8.K0(strPa) && w6.k(strPa)) {
                byte[] bArrX1 = x8.x1(strPa);
                if (com.tencent.mm.sdk.platformtools.y1.h(bArrX1)) {
                    bArrX1 = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Fa(bArrX1, r142);
                }
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                String strR0 = com.tencent.mm.modelimage.c2.ya().R0(i8Var3, bArrX1);
                eo.k.c();
                if (!x8.K0(strR0)) {
                    i8Var3.m1(strR0);
                }
            }
            i8Var3.g1(strF);
            i8Var3.r3(s9.o(s9.u(i8Var2.G)));
            i8Var3.C1(r142);
            i8Var3.G1(str5);
            i8Var3.h1(g9.o(str5));
            i8Var3.p1(r142);
            i8Var3.setType(49);
            u6 u6Var = new u6();
            u6Var.f314487b = i8Var.getMsgId();
            u6Var.f314488c = i8Var.V0();
            ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).ma(i8Var3, u6Var);
            long jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var3);
            eo.k.c();
            if (jKa < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgLogic", eo.k.c() + "insert msg failed :" + jKa, objArr);
                return 0 - eo.k.a();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", eo.k.a() + " new msg inserted to db , local id = " + jKa, objArr);
            i8Var3.setMsgId(jKa);
            j(str5, Long.valueOf(jKa));
            UpdateFailedMsgIdEvent updateFailedMsgIdEvent = new UpdateFailedMsgIdEvent();
            long msgId = i8Var.getMsgId();
            sz szVar = updateFailedMsgIdEvent.f52255g;
            szVar.f214132a = msgId;
            szVar.f214134c = i8Var.V0();
            szVar.f214133b = jKa;
            szVar.f214135d = str5;
            updateFailedMsgIdEvent.e();
            rn0.t tVar = new rn0.t();
            tVar.field_xml = i8Var3.j();
            tVar.field_title = qVarU.f347423f;
            tVar.field_type = qVarU.f347435i;
            tVar.field_description = qVarU.f347427g;
            tVar.field_msgId = jKa;
            tVar.field_appId = qVarU.f347415d;
            tVar.field_msgTalker = i8Var3.V0();
            tVar.field_msgSvrId = i8Var3.P0();
            ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).O0(tVar);
            LinkedList linkedList = s95VarA.f409735f;
            if (J(linkedList, z16)) {
                tl0 tl0Var = new tl0();
                tl0Var.f410838f.addAll(linkedList);
                List listL = L(jKa, str5, tl0Var);
                if (listL.size() > 0) {
                    com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
                    ow.e eVar = (ow.e) bv4.n0.c(ow.e.class);
                    str4 = str5;
                    i16 = 0;
                    e2 e2Var = new e2(jKa, i8Var, str5, qVarU, s95VarA, tl0Var, z16, i8Var3);
                    ((nw.a) eVar).getClass();
                    s1VarD.g(new mp4.a(listL, e2Var));
                } else {
                    str4 = str5;
                    i16 = 0;
                    e(jKa, i8Var.V0(), i8Var.getMsgId(), str4, qVarU, s95VarA, tl0Var, z16);
                }
                str3 = str4;
            } else {
                i16 = 0;
                ((x1) ((mh3.v) bv4.n0.c(mh3.v.class))).getClass();
                str3 = str5;
                l5.ma().b(str3, jKa);
            }
            if (!x8.K0(str2)) {
                ((u5) p53.s1.a()).Fa(str3, str2, nt0.b2.A(str3), i16);
            }
            i8Var2 = i8Var;
            i17 = -1;
            objArr = null;
            r142 = 1;
        }
        return 0;
    }

    public static String N(String str, String str2, String str3, tl0 tl0Var, List list) {
        xn4.w wVar = new xn4.w();
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        int i16 = wVar.f329098d;
        wVar.set(i16 + 0, str);
        if (str2 == null) {
            str2 = "";
        }
        wVar.set(i16 + 1, str2);
        wVar.r(String.valueOf(System.currentTimeMillis()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wVar.k().add(x2.d((zk0) it.next()));
        }
        if (tl0Var.G != null) {
            wVar.o(tl0Var.A);
            String str4 = tl0Var.G.f404200e;
            if (str4 == null) {
                str4 = "";
            }
            wVar.p(str4);
            xn4.a0 a0Var = new xn4.a0();
            String str5 = tl0Var.G.f404199d;
            if (str5 == null) {
                str5 = "";
            }
            a0Var.k(str5);
            String str6 = tl0Var.G.f404200e;
            a0Var.m(str6 != null ? str6 : "");
            wVar.s(a0Var);
        }
        return wVar.toXml();
    }

    public static boolean O(zk0 zk0Var, String str, long j16, boolean z16) {
        if (zk0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "try download data fail, dataitem is null", null);
            return false;
        }
        String strY = y(zk0Var.T, str, j16, true);
        hu0.e1 e1Var = new hu0.e1();
        e1Var.f264898a = zk0Var.f416111u;
        e1Var.f264899b = zk0Var.f416107s;
        e1Var.f264900c = zk0Var.T;
        e1Var.f264901d = strY;
        e1Var.f264903f = zk0Var.R;
        e1Var.f264904g = new Random().nextInt(2147483645) + 1;
        e1Var.f264905h = t(zk0Var, str, j16, 1);
        e1Var.f264906i = r(zk0Var.I, (int) zk0Var.R);
        e1Var.f264907j = false;
        e1Var.f264908k = zk0Var.V1;
        e1Var.f264909l = zk0Var.W1;
        e1Var.f264910m = zk0Var.X1;
        e1Var.f264911n = zk0Var.M;
        e1Var.f264912o = j16;
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).da(e1Var);
        WxFileIndexDirtyEvent wxFileIndexDirtyEvent = new WxFileIndexDirtyEvent();
        wxFileIndexDirtyEvent.f52340g.f214697a = j16;
        wxFileIndexDirtyEvent.e();
        return true;
    }

    public static boolean P(zk0 zk0Var, String str, long j16, boolean z16) {
        if (zk0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "try download thumb error, dataitem is null", null);
            return false;
        }
        String strF = F(zk0Var.T);
        String strY = y(strF, str, j16, true);
        hu0.e1 e1Var = new hu0.e1();
        e1Var.f264900c = strF;
        e1Var.f264901d = strY;
        e1Var.f264898a = zk0Var.f416093m;
        e1Var.f264899b = zk0Var.f416085h;
        e1Var.f264903f = zk0Var.f416118x0;
        e1Var.f264911n = zk0Var.X;
        e1Var.f264904g = new Random().nextInt(2147483645) + 1;
        e1Var.f264905h = H(zk0Var, str, j16, 1);
        e1Var.f264906i = 1;
        e1Var.f264907j = true;
        e1Var.f264908k = zk0Var.V1;
        e1Var.f264909l = zk0Var.W1;
        e1Var.f264910m = zk0Var.X1;
        e1Var.f264912o = j16;
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).da(e1Var);
        WxFileIndexDirtyEvent wxFileIndexDirtyEvent = new WxFileIndexDirtyEvent();
        wxFileIndexDirtyEvent.f52340g.f214697a = j16;
        wxFileIndexDirtyEvent.e();
        return true;
    }

    public static void a(long j16, i8 i8Var) throws SAXException, IOException {
        String str;
        tl0 tl0Var;
        rn0.q qVarU = rn0.q.u(i8Var.j());
        b0 b0VarX = x(qVarU);
        if (b0VarX != null) {
            str = b0VarX.f319627a;
            tl0Var = b0VarX.f319629c;
        } else {
            str = "";
            tl0Var = null;
        }
        if (tl0Var == null) {
            i8Var.C1(5);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, i8Var, true);
        } else {
            i8Var.g1(g(qVarU.f347423f, str, tl0Var));
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, i8Var, true);
        }
    }

    public static void b(String str, String str2) {
        i8 i8Var = new i8();
        i8Var.h1(g9.o(str));
        i8Var.G1(str);
        i8Var.g1(str2);
        i8Var.setType(10000);
        i8Var.C1(6);
        i8Var.p1(0);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var);
    }

    public static void c(long j16, String str, String str2, String str3, tl0 tl0Var) {
        mh3.b0 b0Var = new mh3.b0();
        b0Var.field_msgId = j16;
        b0Var.field_title = str;
        b0Var.field_desc = str2;
        b0Var.field_toUser = str3;
        b0Var.field_dataProto = tl0Var;
        b0Var.field_type = 3;
        b0Var.field_localId = new Random().nextInt(2147483645) + 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", "summerrecord Download RecordMsgStorage insert ret:%b, id:%d, localid:%d", Boolean.valueOf(((c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma()).insert(b0Var)), Long.valueOf(j16), Integer.valueOf(b0Var.field_localId));
        ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ka().f(b0Var, false);
    }

    public static void d(int i16, long j16, String str, String str2, String str3, tl0 tl0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", "buildFavRecordMsgAndSend, favScene: " + i16 + ", msgId: " + j16, null);
        mh3.b0 b0Var = new mh3.b0();
        b0Var.field_msgId = j16;
        b0Var.field_title = str;
        b0Var.field_desc = str2;
        b0Var.field_toUser = str3;
        b0Var.field_dataProto = tl0Var;
        if (i16 != 10) {
            b0Var.field_type = 1;
        } else {
            b0Var.field_type = 2;
        }
        b0Var.field_localId = new Random().nextInt(2147483645) + 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", "summerrecord Fav RecordMsgStorage insert ret:%b, id:%d, localid:%d", Boolean.valueOf(((c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma()).insert(b0Var)), Long.valueOf(j16), Integer.valueOf(b0Var.field_localId));
        ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ka().f(b0Var, false);
    }

    public static void e(long j16, String str, long j17, String str2, rn0.q qVar, s95 s95Var, tl0 tl0Var, boolean z16) {
        mh3.b0 b0Var = new mh3.b0();
        b0Var.field_msgId = j16;
        b0Var.field_oriMsgId = j17;
        b0Var.field_oriMsgTalker = str;
        b0Var.field_toUser = str2;
        b0Var.field_title = qVar.f347423f;
        String str3 = s95Var.f409734e;
        String str4 = qVar.f347427g;
        boolean z17 = x8.f182599a;
        if (str3 == null) {
            str3 = str4;
        }
        b0Var.field_desc = str3;
        b0Var.field_dataProto = tl0Var;
        b0Var.field_type = 0;
        b0Var.field_favFrom = s95Var.f409736g;
        b0Var.field_localId = new Random().nextInt(2147483645) + 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", "summerrecord Normal RecordMsgStorage insert ret:%b, id:%d, oriMsgId:%d localid:%d", Boolean.valueOf(((c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma()).insert(b0Var)), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(b0Var.field_localId));
        ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ka().f(b0Var, z16);
    }

    public static rn0.q f(String str, String str2, tl0 tl0Var) {
        LinkedList linkedList = tl0Var.f410838f;
        rn0.q qVar = new rn0.q();
        qVar.f347423f = str;
        if (str2 != null && str2.length() > 200) {
            str2 = str2.substring(0, 200);
        }
        qVar.f347427g = str2;
        if (x8.L0(linkedList) || !q5.e((zk0) linkedList.get(0))) {
            qVar.f347435i = 19;
            qVar.f347439j = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=page/favorite_record__w_unsupport&from=singlemessage&isappinstalled=0";
        } else {
            qVar.f347435i = 24;
            qVar.f347439j = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=page/common_page__upgrade&btn_text=btn_text_0&text=text008";
        }
        qVar.f347431h = "view";
        qVar.f347428g0 = N(str, str2, nt0.w1.s(), tl0Var, linkedList);
        return qVar;
    }

    public static String g(String str, String str2, tl0 tl0Var) {
        return h(str, str2, tl0Var, "", 0L, "");
    }

    public static String h(String str, String str2, tl0 tl0Var, String str3, long j16, String str4) {
        LinkedList linkedList;
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgLogic", "buildRecordAppMsgXML error: protoItem or datalist is null", null);
            return "";
        }
        rn0.q qVar = new rn0.q();
        qVar.f347423f = str;
        if (str2 != null && str2.length() > 200) {
            str2 = str2.substring(0, 200);
        }
        qVar.f347427g = str2;
        if (linkedList.size() <= 0 || !q5.e((zk0) linkedList.get(0))) {
            qVar.f347435i = 19;
            qVar.f347439j = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=page/favorite_record__w_unsupport&from=singlemessage&isappinstalled=0";
        } else {
            qVar.f347435i = 24;
            qVar.f347439j = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=page/common_page__upgrade&btn_text=btn_text_0&text=text008";
        }
        qVar.f347431h = "view";
        qVar.f347428g0 = N(str, str2, str3, tl0Var, linkedList);
        rn0.t tVarX0 = ((com.tencent.mm.pluginsdk.model.app.g0) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).da()).x0(str4, j16);
        if (tVarX0 != null) {
            qVar.f347415d = tVarX0.field_appId;
        }
        return x2.e(qVar).toXml();
    }

    public static String i(s95 s95Var, String str) {
        LinkedList linkedList;
        if (s95Var == null || (linkedList = s95Var.f409735f) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgLogic", "buildRecordInfoXML error: msgData or msgData.items is null", null);
            boolean z16 = x8.f182599a;
            return str == null ? "" : str;
        }
        tl0 tl0Var = new tl0();
        tl0Var.k(s95Var.f409737h);
        tl0Var.f(s95Var.f409738i);
        return N(s95Var.f409733d, s95Var.f409734e, s95Var.f409736g, tl0Var, linkedList);
    }

    public static void j(String str, Long l16) {
        UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
        long jLongValue = l16.longValue();
        uz uzVar = updateForwardMsgIdEvent.f52257g;
        uzVar.f214304a = jLongValue;
        uzVar.f214305b = 0;
        uzVar.f214306c = str;
        updateForwardMsgIdEvent.e();
    }

    public static boolean k(zk0 zk0Var, String str, long j16) {
        if (zk0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "checkDataOutOfDate fail, dataitem is null", null);
            return true;
        }
        mh3.y yVarO0 = ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).O0(y(zk0Var.T, str, j16, true));
        if (yVarO0 == null || 4 != yVarO0.field_status) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "checkDataOutOfDate ok, status err, code %d", Integer.valueOf(yVarO0.field_errCode));
        return true;
    }

    public static r6 l(String str, long j16, boolean z16) {
        i8 i8VarS1 = sn0.g0.S1(str, j16);
        r6 r6Var = new r6(v55.q.a(v55.p.b(str, j16, i8VarS1 != null ? i8VarS1.P0() : 0L, i8VarS1 != null ? i8VarS1.getCreateTime() : 0L, "", v55.m.f378940m, v55.w.f378994v), z16));
        return r6Var.m() ? r6Var : q(str, j16, z16);
    }

    public static void m(String str, long j16) {
        boolean z16 = false;
        r6 r6VarL = l(str, j16, false);
        boolean zM = r6VarL.m();
        if (zM && w6.g(r6VarL.t(), true)) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgLogic", "do clear resource new, path %s, result %B, exists:%B", r6VarL.o(), Boolean.valueOf(z16), Boolean.valueOf(zM));
    }

    public static zk0 n(String str, String str2) throws SAXException, IOException {
        zk0 zk0VarN;
        s95 s95VarA = A(str);
        if (s95VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "get record msg data error, empty", null);
            return null;
        }
        Iterator it = s95VarA.f409735f.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            if (zk0Var.T.equals(str2)) {
                return zk0Var;
            }
            if (zk0Var.I == 17 && (zk0VarN = n(zk0Var.Q1, str2)) != null) {
                return zk0VarN;
            }
        }
        return null;
    }

    public static s95 o(String str, String str2) throws SAXException, IOException {
        s95 s95VarO;
        s95 s95VarA = A(str);
        if (s95VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "get record msg data error, empty", null);
            return null;
        }
        Iterator it = s95VarA.f409735f.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            if (zk0Var.T.equals(str2)) {
                return s95VarA;
            }
            if (zk0Var.I == 17 && (s95VarO = o(zk0Var.Q1, str2)) != null) {
                return s95VarO;
            }
        }
        return null;
    }

    public static String p(String str, int i16) {
        return rj.k.g((str + i16 + System.currentTimeMillis()).getBytes());
    }

    public static r6 q(String str, long j16, boolean z16) {
        r6 r6Var = new r6(String.format("%s/%d/", C(str, j16), Long.valueOf(j16)));
        if (!z16) {
            return r6Var;
        }
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.H();
        }
        return r6Var;
    }

    public static int r(int i16, int i17) {
        if (2 == i16) {
            return 1;
        }
        if (4 == i16) {
            return 4;
        }
        return i17 > 26214400 ? 7 : 5;
    }

    public static String s(String str, int i16, String str2, String str3, String str4, long j16, long j17, int i17) throws IOException {
        boolean z16;
        String absolutePath;
        String strW = w(str, i17);
        if (x8.K0(strW) || !com.tencent.mm.sdk.platformtools.a3.q() || !rg0.j1.a()) {
            return "";
        }
        r6 r6VarQ = q(str4, j16, true);
        if (i16 != 8 || x8.K0(str2)) {
            z16 = false;
        } else {
            r6VarQ = new r6(String.format("%s/%d/%d/", C(str4, j16), Long.valueOf(j16), Integer.valueOf(str.hashCode() & 255)));
            if (!r6VarQ.m() || !r6VarQ.w()) {
                r6VarQ.H();
            }
            strW = str2;
            z16 = true;
        }
        if (str3 != null && !str3.trim().isEmpty() && !z16) {
            strW = strW + "." + str3;
        }
        File file = new File(strW);
        try {
            absolutePath = file.getCanonicalPath();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RecordMsgLogic", th6, "[-] Fail to get canonical file name.", new Object[0]);
            absolutePath = file.getAbsolutePath();
        }
        int iLastIndexOf = absolutePath.lastIndexOf(47);
        if (iLastIndexOf >= 0) {
            absolutePath = absolutePath.substring(iLastIndexOf + 1);
        }
        String strTa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ta(v55.p.b(str4, j16, j17, 0L, "", v55.m.f378940m, v55.w.f378994v), absolutePath, new r6(r6VarQ, absolutePath).o());
        q7.f(strTa, -1L, 3, false);
        return strTa;
    }

    public static String t(zk0 zk0Var, String str, long j16, int i16) {
        return zk0Var == null ? "" : s(zk0Var.T, zk0Var.I, zk0Var.f416077d, zk0Var.K, str, j16, 0L, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:330:0x02ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static vq4.c u(android.content.Context r16, com.tencent.mm.autogen.events.DoFavoriteEvent r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 1614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.g2.u(android.content.Context, com.tencent.mm.autogen.events.DoFavoriteEvent, java.lang.String):vq4.c");
    }

    public static String v(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "get contact null, username %s", str);
            return "";
        }
        String strL2 = d3VarN.l2();
        if (!com.tencent.mm.storage.d3.E4(strL2)) {
            return strL2;
        }
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        List listM = nt0.s1.m(str);
        String strS = nt0.w1.s();
        if (listM == null || listM.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "get members from username error, content empty", null);
            return strL2;
        }
        LinkedList linkedList = (LinkedList) listM;
        linkedList.remove(strS);
        linkedList.add(0, strS);
        return nt0.s1.i(listM, 3, strL2);
    }

    public static String w(String str, int i16) {
        boolean z16 = x8.f182599a;
        if (i16 == 1) {
            return str;
        }
        return i16 + "_" + str;
    }

    public static final b0 x(rn0.q qVar) throws SAXException, IOException {
        if (qVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "fixMsgContent error, parse appmsg error", null);
            return null;
        }
        s95 s95VarA = A(qVar.f347428g0);
        if (s95VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgLogic", "fixMsgContent error, parse record data error", null);
            return null;
        }
        tl0 tl0Var = new tl0();
        tl0Var.f410838f = new LinkedList();
        tl0Var.k(s95VarA.f409737h);
        tl0Var.f(s95VarA.f409738i);
        tl0Var.p(s95VarA.f409733d);
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ih);
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.uv);
        ArrayList arrayList = new ArrayList();
        Iterator it = s95VarA.f409735f.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            if (zk0Var.I == 8 && zk0Var.R > 26214400) {
                zk0Var.k0(1);
                zk0Var.p0(string);
                arrayList.add(string2 + " " + zk0Var.f416077d);
                zk0Var.R0(null);
                zk0Var.l0(null);
                zk0Var.d0(null);
                zk0Var.e0(null);
                zk0Var.f416115w = 0;
                zk0Var.f416117x = true;
                zk0Var.u0(string.length());
            }
            tl0Var.f410838f.add(zk0Var);
        }
        String[] strArrSplit = s95VarA.f409734e.split("\n");
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split(":");
            if (strArrSplit2.length != 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgLogic", "parse str(%s) of desc(%s) fail", str, s95VarA.f409734e);
            } else {
                if (arrayList.contains(strArrSplit2[1])) {
                    stringBuffer.append(strArrSplit2[0] + ":" + string);
                } else {
                    stringBuffer.append(str);
                }
                stringBuffer.append('\n');
            }
        }
        String string3 = stringBuffer.toString();
        String strSubstring = string3.substring(0, string3.length() - 1);
        tl0Var.e(strSubstring);
        return new b0(strSubstring, s95VarA.f409736g, tl0Var);
    }

    public static String y(String str, String str2, long j16, boolean z16) {
        if (z16) {
            return str + "@record_download@" + j16;
        }
        return str + "@record_upload@" + j16;
    }

    public static mh3.y z(hu0.e1 e1Var) {
        mh3.y yVar = new mh3.y();
        yVar.field_mediaId = e1Var.f264901d;
        yVar.field_localId = e1Var.f264904g;
        yVar.field_cdnKey = e1Var.f264898a;
        yVar.field_cdnUrl = e1Var.f264899b;
        yVar.field_dataId = e1Var.f264900c;
        yVar.field_totalLen = (int) e1Var.f264903f;
        yVar.field_offset = (int) e1Var.f264902e;
        yVar.field_path = e1Var.f264905h;
        yVar.field_type = 1;
        yVar.field_fileType = e1Var.f264906i;
        yVar.field_isThumb = e1Var.f264907j;
        yVar.field_tpaeskey = e1Var.f264908k;
        yVar.field_tpauthkey = e1Var.f264909l;
        yVar.field_tpdataurl = e1Var.f264910m;
        return yVar;
    }
}
