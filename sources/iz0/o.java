package iz0;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.events.ReceiveAANewXmlEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.wallet_core.utils.m0;
import com.tencent.mm.plugin.wallet_core.utils.r0;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.tools.q3;
import cs.q0;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.g9;
import nt0.s1;
import nt0.w1;
import p53.t0;
import r53.i3;
import rg0.j1;
import sn0.g0;
import wq4.a0;
import wq4.cz5;

/* loaded from: classes10.dex */
public abstract class o {
    public static String a(String str, String str2) {
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = !x8.K0(str2);
        boolean z17 = !x8.K0(str);
        if (z16) {
            sb6.append(str2);
        }
        if (z16 && z17) {
            sb6.append("\n");
        }
        if (z17) {
            sb6.append(str);
        }
        return sb6.toString();
    }

    public static void b(String str) {
        j1.i();
        String str2 = (String) j1.u().d().m(y2.USERINFO_RECENT_LAUNCH_AA_GROUP_STRING_SYNC, null);
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(",");
        if (!x8.K0(str2)) {
            int i16 = 1;
            for (String str3 : str2.split(",")) {
                if (!str3.equals(str) && i16 < 5) {
                    sb6.append(str3);
                    sb6.append(",");
                    i16++;
                }
            }
        }
        sb6.deleteCharAt(sb6.length() - 1);
        j1.i();
        j1.u().d().x(y2.USERINFO_RECENT_LAUNCH_AA_GROUP_STRING_SYNC, sb6.toString());
    }

    public static synchronized void c(String str, String str2, ReceiveAANewXmlEvent receiveAANewXmlEvent) {
        kz0.c cVarG0;
        i8 i8VarCh;
        if (!x8.K0(str)) {
            rn0.q qVarU = rn0.q.u(str);
            str.trim().replace(" ", "");
            if (qVarU != null && !x8.K0(qVarU.f347497x1)) {
                String str3 = qVarU.f347497x1;
                kz0.c cVarG02 = fz0.e.aa().G0(str3);
                Object[] objArr = new Object[5];
                boolean z16 = true;
                objArr[0] = Boolean.valueOf(cVarG02 == null);
                objArr[1] = str3;
                if (cVarG02 == null || !cVarG02.field_insertmsg) {
                    z16 = false;
                }
                objArr[2] = Boolean.valueOf(z16);
                objArr[3] = str2;
                objArr[4] = Long.valueOf(cVarG02 != null ? cVarG02.field_localMsgId : 0L);
                m2.j("MicroMsg.AAUtil", "checkIfInsertAAMsg, record==null: %s, billNo: %s, insertMsg: %s, chatroom: %s, localMsgId: %s", objArr);
                if (cVarG02 == null) {
                    m2.e("MicroMsg.AAUtil", "checkIfInsertAAMsg, record is null, ignore", null);
                    m(str3, false, 0L);
                }
                if (cVarG02 != null && cVarG02.field_insertmsg) {
                    long j16 = cVarG02.field_localMsgId;
                    if (j16 > 0 && ((i8VarCh = g0.ch("talker-ignore", j16)) == null || i8VarCh.getMsgId() <= 0)) {
                        m2.j("MicroMsg.AAUtil", "checkIfInsertAAMsg, the oldMsgInfo has deleted, ignore this", null);
                        fz0.e.aa().delete(cVarG02, new String[0]);
                        return;
                    }
                }
                if (cVarG02 == null || !cVarG02.field_insertmsg || cVarG02.field_localMsgId <= 0) {
                    m2.j("MicroMsg.AAUtil", "checkIfInsertAAMsg, insert new aa msg", null);
                    l(str, str2);
                    if (receiveAANewXmlEvent != null && (cVarG0 = fz0.e.aa().G0(str3)) != null) {
                        u(cVarG0.field_localMsgId, receiveAANewXmlEvent.f51999g.f214285f);
                    }
                } else {
                    m2.j("MicroMsg.AAUtil", "checkIfInsertAAMsg, update aa msg", null);
                    s(cVarG02.field_localMsgId, str);
                    if (receiveAANewXmlEvent != null) {
                        u(cVarG02.field_localMsgId, receiveAANewXmlEvent.f51999g.f214285f);
                    }
                }
            }
        }
    }

    public static double d(String str, String str2, int i16, int i17) {
        try {
            return new BigDecimal(x8.F(str.trim(), 0.0d) == 0.0d ? "0" : str.trim()).divide(new BigDecimal(str2.trim()), i16, i17).doubleValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.AAUtil", e16, "", new Object[0]);
            return 0.0d;
        }
    }

    public static boolean e(Activity activity, wq4.g0 g0Var) {
        int i16 = g0Var.f399539d;
        if (i16 == 1) {
            m2.j("MicroMsg.AAUtil", "need realname verify", null);
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.LaunchAAUI");
            bundle.putString("realname_verify_process_jump_plugin", "aa");
            return qf4.q.g(activity, g0Var.f399540e, 0, g0Var.f399541f, g0Var.f399542g, bundle, false, null, null, 0, 2);
        }
        if (i16 == 2) {
            m2.j("MicroMsg.AAUtil", "need upload credit", null);
            qf4.q.h(activity, g0Var.f399540e, g0Var.f399543h, g0Var.f399541f, g0Var.f399542g, false, null);
            return true;
        }
        m2.j("MicroMsg.AAUtil", "realnameGuideFlag =  " + g0Var.f399539d, null);
        return false;
    }

    public static a0 f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a0 a0Var = (a0) it.next();
            if (a0Var.f394327d.equals(w1.s())) {
                return a0Var;
            }
        }
        m2.j("MicroMsg.AAUtil", "not contains self", null);
        return null;
    }

    public static ArrayList g(hx2.a aVar, List list) {
        hx2.b bVar;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
            hx2.b bVar2 = (hx2.b) aVar.N.get(Integer.valueOf(i16));
            if (bVar2 != null) {
                if (map2.containsKey(bVar2.f265584a)) {
                    hx2.b bVar3 = (hx2.b) map2.get(bVar2.f265584a);
                    Integer num = (Integer) map3.get(bVar2.f265584a);
                    if (bVar3 != null) {
                        String str = bVar3.f265588e;
                        String str2 = i16 + bVar2.f265586c + bVar2.f265588e;
                        hx2.b bVar4 = new hx2.b();
                        bVar4.f265584a = bVar3.f265584a;
                        bVar4.f265586c = bVar3.f265586c;
                        bVar4.f265587d = bVar3.f265587d;
                        bVar4.f265588e = a(str2, str);
                        map2.put(bVar4.f265584a, bVar4);
                        map3.put(bVar4.f265584a, num);
                        map.put(num, bVar4);
                    }
                } else {
                    int size = map3.size() + 1;
                    hx2.b bVar5 = new hx2.b();
                    bVar5.f265584a = bVar2.f265584a;
                    bVar5.f265586c = bVar2.f265586c;
                    bVar5.f265587d = bVar2.f265587d;
                    bVar5.f265588e = i16 + bVar2.f265586c + bVar2.f265588e;
                    map2.put(bVar5.f265584a, bVar5);
                    map3.put(bVar5.f265584a, Integer.valueOf(size));
                    map.put(Integer.valueOf(size), bVar5);
                }
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (map2.containsKey(str3) && (bVar = (hx2.b) map2.get(str3)) != null) {
                cz5 cz5Var = new cz5();
                cz5Var.f396906d = bVar.f265584a;
                cz5Var.f396907e = bVar.f265588e;
                arrayList.add(cz5Var);
            }
        }
        return arrayList;
    }

    public static HashMap h(hx2.a aVar) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        for (int i16 = 1; i16 <= aVar.N.size(); i16++) {
            hx2.b bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
            if (bVar != null) {
                if (map2.containsKey(bVar.f265584a)) {
                    hx2.b bVar2 = (hx2.b) map2.get(bVar.f265584a);
                    Integer num = (Integer) map3.get(bVar.f265584a);
                    if (bVar2 != null) {
                        String str = bVar2.f265588e;
                        String str2 = i16 + bVar.f265586c + bVar.f265588e;
                        hx2.b bVar3 = new hx2.b();
                        bVar3.f265584a = bVar2.f265584a;
                        bVar3.f265586c = bVar2.f265586c;
                        bVar3.f265587d = bVar2.f265587d;
                        bVar3.f265588e = a(str2, str);
                        map2.put(bVar3.f265584a, bVar3);
                        map3.put(bVar3.f265584a, num);
                        map.put(num, bVar3);
                    }
                } else {
                    int size = map3.size() + 1;
                    hx2.b bVar4 = new hx2.b();
                    bVar4.f265584a = bVar.f265584a;
                    bVar4.f265586c = bVar.f265586c;
                    bVar4.f265587d = bVar.f265587d;
                    bVar4.f265588e = i16 + bVar.f265586c + bVar.f265588e;
                    map2.put(bVar4.f265584a, bVar4);
                    map3.put(bVar4.f265584a, Integer.valueOf(size));
                    map.put(Integer.valueOf(size), bVar4);
                }
            }
        }
        return map;
    }

    public static List i(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.AAUtil", "illegal chatroomName", null);
            return new ArrayList();
        }
        if (!d3.E4(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(w1.s());
            arrayList.add(str);
            return arrayList;
        }
        try {
            List listD1 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().d1(str);
            return listD1 == null ? new ArrayList() : listD1;
        } catch (Exception e16) {
            m2.e("MicroMsg.AAUtil", "getChatroomMemberList error! %s", e16.getMessage());
            return new ArrayList();
        }
    }

    public static String j(int i16, String str) {
        if (x8.K0(str)) {
            return "";
        }
        int length = (str.length() - str.replaceAll("\n", "").length()) + i16;
        int iC = q3.c(length, str);
        if (iC <= 0 || iC >= length || iC >= str.length()) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str.substring(0, iC + 1));
        stringBuffer.append("...");
        return stringBuffer.toString();
    }

    public static ArrayList k(List list, String str, boolean z16, boolean z17) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!z16 || !str2.equals(w1.s())) {
                if (!z17 || o(str, str2)) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    public static synchronized void l(String str, String str2) {
        rn0.q qVarU;
        if (!x8.K0(str) && (qVarU = rn0.q.u(str)) != null && !x8.K0(qVarU.f347497x1)) {
            kz0.c cVarG0 = fz0.e.aa().G0(qVarU.f347497x1);
            Object[] objArr = new Object[5];
            boolean z16 = false;
            objArr[0] = qVarU.f347497x1;
            objArr[1] = str2;
            objArr[2] = cVarG0;
            if (cVarG0 != null && cVarG0.field_insertmsg) {
                z16 = true;
            }
            objArr[3] = Boolean.valueOf(z16);
            objArr[4] = Long.valueOf(cVarG0 != null ? cVarG0.field_localMsgId : 0L);
            m2.j("MicroMsg.AAUtil", "insertAAMsg, billNo: %s, chatroom: %s, oldRecord: %s, insertMsg: %s, localMsgId: %s", objArr);
            if (cVarG0 == null) {
                m2.e("MicroMsg.AAUtil", "insertAAMsg, record is null!!", null);
                return;
            }
            if (!cVarG0.field_insertmsg || cVarG0.field_localMsgId <= 0) {
                i8 i8Var = new i8();
                i8Var.h1(g9.o(str2));
                i8Var.setType(436207665);
                i8Var.g1(w1.s() + ":\n" + str);
                StringBuilder sb6 = new StringBuilder("");
                sb6.append(System.currentTimeMillis());
                String strG = rj.k.g(sb6.toString().getBytes());
                ((y40.b) ((t0) n0.c(t0.class))).getClass();
                i8Var.m1("THUMBNAIL_DIRPATH://th_" + strG);
                i8Var.p1(1);
                i8Var.G1(str2);
                i8Var.C1(3);
                i8Var.setMsgId(g9.x(i8Var));
                m2.j("MicroMsg.AAUtil", "finish insert aa msg", null);
                String strFa = ((y40.b) ((t0) n0.c(t0.class))).Fa(i8Var, v55.w.f378984i, strG, null, true);
                vu0.a aVarB = vu0.a.b();
                String str3 = qVarU.f347433h1;
                wu0.f fVar = new wu0.f();
                fVar.f417285f = strFa;
                fVar.f417281b = true;
                aVarB.h(str3, null, fVar.a());
                m(qVarU.f347497x1, true, i8Var.getMsgId());
                rn0.t tVar = new rn0.t();
                qVarU.j(tVar);
                tVar.field_msgId = i8Var.getMsgId();
                tVar.field_msgTalker = i8Var.V0();
                tVar.field_msgSvrId = i8Var.P0();
                ((com.tencent.mm.pluginsdk.model.app.g0) ((q0) ((ds.q0) n0.c(ds.q0.class))).da()).O0(tVar);
            }
        }
    }

    public static synchronized void m(String str, boolean z16, long j16) {
        if (!x8.K0(str)) {
            m2.j("MicroMsg.AAUtil", "insertOrUpdateAARecord, billNo: %s, insertMsg: %s", str, Boolean.valueOf(z16));
            kz0.c cVar = new kz0.c();
            cVar.field_billNo = str;
            cVar.field_insertmsg = z16;
            cVar.field_localMsgId = j16;
            fz0.e.aa().replace(cVar);
        }
    }

    public static synchronized void n(String str, String str2, kz0.a aVar, String str3, boolean z16) {
        i8 i8Var = new i8();
        i8Var.p1(0);
        i8Var.G1(str2);
        i8Var.C1(3);
        i8Var.g1(str);
        i8Var.h1(g9.m(str2, System.currentTimeMillis() / 1000));
        i8Var.setType(10000);
        if (z16) {
            i8Var.i1(i8Var.F0() | 8);
        }
        long jKa = ((u1) ((i3) j1.s(i3.class))).Ka().Ka(i8Var);
        m2.j("MicroMsg.AAUtil", "insertPaySysMsg, inserted msgId: %s", Long.valueOf(jKa));
        if (aVar == null) {
            aVar = new kz0.a();
        }
        if (jKa > 0) {
            aVar.field_payMsgId = str3;
            aVar.field_chatroom = str2;
            aVar.field_insertmsg = true;
            aVar.field_msgId = jKa;
            fz0.e.fa().replace(aVar);
        }
    }

    public static boolean o(String str, String str2) {
        if (!d3.E4(str)) {
            return true;
        }
        ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
        List listM = s1.m(str);
        if (listM == null || ((LinkedList) listM).size() <= 0) {
            return true;
        }
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            if (str2.equals((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static synchronized void p(String str, String str2, String str3) {
        kz0.c cVarG0 = fz0.e.aa().G0(str);
        m2.j("MicroMsg.AAUtil", "setAARecordAfterLaunchAA, billNo: %s, chatroom: %s, msgContent==null:%s, oldRecord: %s", str, str2, Boolean.valueOf(x8.K0(str3)), cVarG0);
        if (cVarG0 == null) {
            m(str, false, 0L);
        }
        c(str3, str2, null);
    }

    public static void q(Context context, String str, boolean z16, String str2, String str3, String str4, int i16) {
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str;
        payInfo.f181649e = 42;
        if (z16) {
            payInfo.f181651g = 14;
        } else {
            payInfo.f181651g = 1;
        }
        Bundle bundle = new Bundle();
        bundle.putString("extinfo_key_1", str3);
        m0 m0VarA = m0.f170895e.a(str4);
        r0 r0VarA = r0.f170942e.a(str3);
        bundle.putInt("chat_type", m0VarA.f170905d);
        bundle.putInt("send_type", r0VarA.f170947d);
        payInfo.f181662u = bundle;
        com.tencent.mm.wallet_core.b.a().getClass();
        payInfo.f181662u.putString("extinfo_key_2", str2);
        ((mq4.p) n0.c(mq4.p.class)).startSNSPay(context, payInfo);
    }

    public static double r(double d16) {
        return d("" + d16, "100", 2, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00fe A[Catch: all -> 0x011a, TRY_LEAVE, TryCatch #0 {, blocks: (B:38:0x000c, B:40:0x0012, B:42:0x0018, B:44:0x0020, B:46:0x0040, B:48:0x004b, B:50:0x0053, B:51:0x0099, B:53:0x00b5, B:54:0x00b9, B:55:0x00c4, B:56:0x00ed, B:57:0x00fe), top: B:63:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void s(long r12, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iz0.o.s(long, java.lang.String):void");
    }

    public static void t(long j16, String str) throws UnsupportedEncodingException {
        m2.j("MicroMsg.AAUtil", "do update sys msg, %s, %s", Long.valueOf(j16), str);
        i8 i8VarCh = g0.ch("talker-ignore", j16);
        if (i8VarCh == null) {
            m2.e("MicroMsg.AAUtil", "incorrect msgid", null);
        }
        Map mapC = da.c(str, "sysmsg", null);
        String strDecode = "";
        if (mapC != null) {
            String str2 = (String) mapC.get(".sysmsg.paymsg.appmsgcontent");
            if (x8.K0(str2)) {
                m2.e("MicroMsg.AAUtil", "empty appmsgcontent!", null);
            } else {
                try {
                    strDecode = URLDecoder.decode(str2, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    m2.e("MicroMsg.AAUtil", e16.getMessage(), null);
                }
            }
        }
        if (!x8.K0(strDecode)) {
            i8VarCh.g1(strDecode);
        }
        ((u1) ((i3) j1.s(i3.class))).Ka().sb(j16, i8VarCh);
    }

    public static synchronized void u(long j16, long j17) {
        i8 i8VarCh = g0.ch("talker-ignore", j16);
        if (i8VarCh != null) {
            i8VarCh.v1(j17);
            g0.U0.s(i8VarCh.V0(), i8VarCh.getMsgId(), i8VarCh);
        }
    }
}
