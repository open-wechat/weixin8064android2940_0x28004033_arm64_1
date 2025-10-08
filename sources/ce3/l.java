package ce3;

import android.content.Context;
import android.os.Looper;
import android.text.SpannableString;
import android.util.Pair;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PatSuccessEvent;
import com.tencent.mm.autogen.mmdata.rpt.RevokePatActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.SendPatActionReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.span.BoldForegroundColorSpan;
import ia0.f1;
import iw1.d0;
import iw1.e0;
import ja0.k0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nt0.b2;
import nt0.g9;
import nt0.kc;
import nt0.s1;
import nt0.w1;
import nt0.x1;
import org.json.JSONException;
import r53.i3;
import rd5.t0;
import rg0.j1;
import sn0.g0;
import v55.r0;
import v55.s0;
import wq4.rt4;
import wq4.st4;
import wq4.tt4;
import wq4.wm5;
import wq4.xm5;
import x90.x;

@cv4.b
/* loaded from: classes7.dex */
public class l extends w implements de3.j, u0 {

    /* renamed from: g, reason: collision with root package name */
    public static final int f23249g = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_send_pat_frequency_limit_interval, 10000);

    /* renamed from: h, reason: collision with root package name */
    public static final Map f23250h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public static final int f23251i = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_pat_send_pat_msg_delay_interval, 5000);

    /* renamed from: m, reason: collision with root package name */
    public static final int f23252m = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_pat_avatar_revoke_pat_msg_interval, 10000);

    /* renamed from: e, reason: collision with root package name */
    public fe3.c f23254e;

    /* renamed from: d, reason: collision with root package name */
    public final Set f23253d = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final q3 f23255f = new q3(Looper.getMainLooper(), new i(this));

    public static void ma(SendPatActionReportStruct sendPatActionReportStruct) {
        if (sendPatActionReportStruct != null) {
            String str = sendPatActionReportStruct.f57297f;
            String str2 = sendPatActionReportStruct.f57298g;
            sendPatActionReportStruct.f57309r = sendPatActionReportStruct.b("FromStatusID", ((f1) ((k0) n0.c(k0.class))).sa(str), true);
            sendPatActionReportStruct.f57310s = sendPatActionReportStruct.b("ToStatusID", ((f1) ((k0) n0.c(k0.class))).sa(str2), true);
            sendPatActionReportStruct.f57311t = sendPatActionReportStruct.b("FromStatusIcon", ((f1) ((k0) n0.c(k0.class))).ma(str), true);
            sendPatActionReportStruct.f57312u = sendPatActionReportStruct.b("ToStatusIcon", ((f1) ((k0) n0.c(k0.class))).ma(str2), true);
        }
    }

    public int Ba(rt4 rt4Var, long j16) {
        int i16 = -1;
        for (int i17 = 0; i17 < rt4Var.f409277e.size(); i17++) {
            if (((st4) rt4Var.f409277e.get(i17)).f410156g == j16) {
                i16 = i17;
            }
        }
        return i16;
    }

    public final String Ca(int i16) {
        return a3.f181960a.getString(i16).replaceAll("\\[", "{").replaceAll("]", "}");
    }

    public String Fa(Pair pair) {
        return w1.s() + "_" + pair.first + "_" + pair.second;
    }

    public CharSequence Ia(Context context, int i16, String str, String str2, int i17) {
        rn0.q qVarU;
        rt4 rt4Var = new rt4();
        if (i16 == 889192497) {
            ((l) ((de3.j) n0.c(de3.j.class))).getClass();
            rt4Var = s0.e(str);
        } else if (i16 == 922746929 && (qVarU = rn0.q.u(str)) != null) {
            rt4Var = ((de3.a) qVarU.x(de3.a.class)).f210580b;
        }
        try {
            if (rt4Var.f409277e.size() > 0) {
                st4 st4Var = (st4) rt4Var.f409277e.getLast();
                de3.p pVarSa = ((r) n0.c(r.class)).sa(st4Var, str2);
                SpannableString spannableString = new SpannableString(pVarSa.f210590a);
                List<de3.o> list = pVarSa.f210593d;
                if (((LinkedList) list).size() > 0) {
                    for (de3.o oVar : list) {
                        spannableString.setSpan(((f1) ((k0) n0.c(k0.class))).ya(null, oVar.f210589c, s44.c.PATMSG_NO_BG, i17), oVar.f210587a, oVar.f210588b, 17);
                    }
                }
                String strS = w1.s();
                if (!st4Var.f410153d.equals(strS) && st4Var.f410154e.equals(strS) && st4Var.f410157h == 0) {
                    List list2 = pVarSa.f210591b;
                    if (!((ArrayList) list2).isEmpty()) {
                        BoldForegroundColorSpan boldForegroundColorSpan = new BoldForegroundColorSpan(context.getResources().getColor(R.color.FG_0));
                        String string = context.getString(R.string.f48495hg1);
                        int iIndexOf = pVarSa.f210590a.indexOf(string, ((Integer) ((Pair) ((ArrayList) list2).get(0)).second).intValue());
                        int length = string.length() + iIndexOf;
                        if (length > spannableString.length()) {
                            length = spannableString.length();
                        }
                        spannableString.setSpan(boldForegroundColorSpan, iIndexOf, length, 17);
                    }
                }
                ((w90.e) ((x) n0.c(x.class))).getClass();
                return a0.n(context, spannableString, i17);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.PatMsgExtension", e16, "", new Object[0]);
        }
        return "";
    }

    public String Ka(String str, String str2) {
        int iIntValue;
        String strS = w1.s();
        try {
            iIntValue = ((Integer) p.b(str, "pat_user_suffix_version")).intValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.PatUserMMKV", e16, "", new Object[0]);
            iIntValue = 0;
        }
        m2.j("MicroMsg.PatMsgExtension", "pattedUser %s, version %d", str, Integer.valueOf(iIntValue));
        if (str.equals(strS)) {
            String str3 = (String) j1.u().d().m(y2.USERINFO_PAT_SUFFIX_STRING_SYNC, null);
            return x8.K0(str3) ? Ca(R.string.ii6) : iIntValue == 0 ? String.format(Ca(R.string.ii8), str3) : String.format(Ca(R.string.ii7), str3);
        }
        String strA = p.a(str);
        m2.j("MicroMsg.PatMsgExtension", "pattedUser %s, suffix %s", str, strA);
        String strS2 = d3.E4(str2) ? b2.s(str2, str, true) : x1.c(str);
        return x8.K0(strA) ? String.format(Ca(R.string.ii9), strS2) : iIntValue == 0 ? String.format(Ca(R.string.iia), strS2, strA) : String.format(Ca(R.string.ii_), strS2, strA);
    }

    public Pair Ma(String str, String str2, String str3, String str4, int i16, long j16) {
        i8 i8VarB6;
        boolean z16;
        int i17;
        String str5 = str;
        if (x8.N0(str2, str5, str3)) {
            return Pair.create(0L, 0L);
        }
        if (str5.equals(w1.s())) {
            str5 = str2;
        }
        if (!d3.A4(str5) || ((h2) ((u1) ((i3) j1.s(i3.class))).aa()).n(str5) || (i8VarB6 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(str5)) == null || i8VarB6.getMsgId() <= 0 || i8VarB6.getType() != 922746929) {
            long jM = g9.m(str5, i16);
            i8 i8Var = new i8();
            rt4 rt4Var = new rt4();
            rt4Var.f409276d = str5;
            st4 st4Var = new st4();
            st4Var.f410155f = str4;
            st4Var.f410156g = jM;
            st4Var.f410153d = str2;
            st4Var.f410154e = str3;
            st4Var.f410158i = j16;
            String strV = j1.u().d().v(y2.USERINFO_PAT_SUFFIX_STRING_SYNC, "");
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_PAT_SUFFIX_MODIFY_TIP_TIMESTAMP_LONG;
            long jT = r2VarD.t(y2Var, 0L);
            r2 r2VarD2 = j1.u().d();
            y2 y2Var2 = y2.USERINFO_PAT_SUFFIX_MODIFY_TIP_COUNT_INT;
            int iR = r2VarD2.r(y2Var2, 0);
            if (str3.equals(w1.s()) && !x8.K0(strV)) {
                if (kc.c() - jT > ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_pat_suffix_modify_tip_time_interval, 86400L) * 1000) {
                    if (iR < ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_pat_suffix_modify_tip_max_count, Integer.MAX_VALUE)) {
                        m2.j("MicroMsg.PatMsgExtension", "show modify tip %s %s %s %s %s", Long.valueOf(j16), str2, Long.valueOf(jT), Integer.valueOf(iR), strV);
                        st4Var.f410159m = 1;
                        j1.u().d().x(y2Var, Long.valueOf(kc.c()));
                        j1.u().d().x(y2Var2, Integer.valueOf(iR + 1));
                    }
                }
            }
            rt4Var.f409277e.add(st4Var);
            rn0.q qVar = new rn0.q();
            de3.a aVar = new de3.a();
            aVar.f210580b = rt4Var;
            qVar.f(aVar);
            qVar.f347435i = 62;
            qVar.f347423f = a3.f181960a.getString(R.string.giz);
            qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
            i8Var.g1(rn0.q.t(qVar, "", null));
            i8Var.p1(0);
            i8Var.G1(str5);
            i8Var.v1(j16);
            i8Var.h1(jM);
            i8Var.setType(922746929);
            ((r) n0.c(r.class)).aa(i8Var.P0(), st4Var);
            long jX = g9.x(i8Var);
            m2.j("MicroMsg.PatMsgExtension", "insert pat msg %d %s %s", Long.valueOf(jX), Integer.toHexString(i8Var.getType()), Integer.toHexString(922746929));
            return Pair.create(Long.valueOf(jX), Long.valueOf(jM));
        }
        long createTime = i16 * 1000;
        if (createTime <= i8VarB6.getCreateTime()) {
            createTime = i8VarB6.getCreateTime() + 1;
        }
        st4 st4Var2 = new st4();
        st4Var2.f410155f = str4;
        st4Var2.f410156g = createTime;
        st4Var2.f410153d = str2;
        st4Var2.f410154e = str3;
        st4Var2.f410158i = j16;
        rt4 rt4VarE = s0.e(i8VarB6.j());
        rt4VarE.f409276d = i8VarB6.V0();
        LinkedList linkedList = rt4VarE.f409277e;
        m2.j("MicroMsg.PatMsgExtension", "All svrIds in recordList:", null);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            m2.j("MicroMsg.PatMsgExtension", "svrId: " + ((st4) it.next()).f410158i, null);
            i8VarB6 = i8VarB6;
        }
        i8 i8Var2 = i8VarB6;
        Iterator it5 = linkedList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                z16 = true;
                break;
            }
            long j17 = ((st4) it5.next()).f410158i;
            long j18 = st4Var2.f410158i;
            if (j17 == j18 && j17 != 0) {
                m2.j("MicroMsg.PatMsgExtension", "checkPatSvrId failed, svrId %d already exists", Long.valueOf(j18));
                z16 = false;
                break;
            }
        }
        if (z16) {
            linkedList.add(st4Var2);
        }
        rn0.q qVar2 = new rn0.q();
        de3.a aVar2 = new de3.a();
        aVar2.f210580b = rt4VarE;
        qVar2.f(aVar2);
        qVar2.f347435i = 62;
        qVar2.f347423f = a3.f181960a.getString(R.string.giz);
        qVar2.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        i8Var2.g1(rn0.q.t(qVar2, "", null));
        long msgId = i8Var2.getMsgId();
        if (msgId != 0) {
            i17 = 1;
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(msgId, i8Var2, true);
        } else {
            i17 = 1;
        }
        ((r) n0.c(r.class)).aa(i8Var2.P0(), st4Var2);
        m2.j("MicroMsg.PatMsgExtension", "update pat msg %d, index %d", Long.valueOf(msgId), Integer.valueOf(linkedList.size() - i17));
        return Pair.create(Long.valueOf(msgId), Long.valueOf(createTime));
    }

    public final boolean Na(String str, Pair pair) {
        return ((Long) pair.second).longValue() <= ((u1) ((i3) j1.s(i3.class))).Ka().I3(str);
    }

    public boolean Pa(long j16, String str) {
        Set set = this.f23253d;
        if (((HashSet) set).contains(Long.valueOf(j16))) {
            return true;
        }
        i8 i8VarCh = g0.ch(str, j16);
        if (i8VarCh != null && i8VarCh.getMsgId() > 0) {
            Iterator it = s0.e(i8VarCh.j()).f409277e.iterator();
            boolean z16 = true;
            while (it.hasNext()) {
                z16 &= ((st4) it.next()).f410157h == 1;
            }
            if (z16) {
                ((HashSet) set).add(Long.valueOf(j16));
                return true;
            }
        }
        return false;
    }

    public String Ra(rt4 rt4Var) {
        rn0.q qVar = new rn0.q();
        de3.a aVar = new de3.a();
        aVar.f210580b = rt4Var;
        qVar.f(aVar);
        qVar.f347435i = 62;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        return rn0.q.t(qVar, null, null);
    }

    public rt4 Sa(String str) {
        return s0.e(str);
    }

    public List Ta(i8 i8Var) {
        if (i8Var == null || i8Var.getType() != 922746929) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        rt4 rt4VarE = s0.e(i8Var.j());
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(i8Var.getMsgId());
        LinkedList linkedList = rt4VarE.f409277e;
        objArr[1] = Integer.valueOf(linkedList == null ? 0 : linkedList.size());
        m2.j("MicroMsg.PatMsgExtension", "split pat msg [%d] to %d child msg", objArr);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            st4 st4Var = (st4) it.next();
            i8 i8Var2 = new i8();
            rt4 rt4Var = new rt4();
            rt4Var.f409276d = rt4VarE.f409276d;
            r0 r0Var = new r0();
            r0Var.f410155f = st4Var.f410155f;
            r0Var.f378967o = st4Var.f410155f;
            r0Var.f410156g = st4Var.f410156g;
            r0Var.f410153d = st4Var.f410153d;
            r0Var.f410154e = st4Var.f410154e;
            r0Var.f410158i = st4Var.f410158i;
            rt4Var.f409277e.add(r0Var);
            rn0.q qVar = new rn0.q();
            de3.a aVar = new de3.a();
            aVar.f210580b = rt4Var;
            qVar.f(aVar);
            qVar.f347435i = 62;
            qVar.f347423f = a3.f181960a.getString(R.string.giz);
            qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
            i8Var2.g1(rn0.q.t(qVar, "", null));
            i8Var2.setType(922746929);
            i8Var2.p1(0);
            i8Var2.G1(i8Var.V0());
            i8Var2.v1(st4Var.f410158i);
            i8Var2.h1(st4Var.f410156g);
            arrayList.add(i8Var2);
        }
        return arrayList;
    }

    public boolean aa(int i16, String str, String str2) {
        List listM;
        if ((!d3.A4(str) && !d3.D4(str)) || d3.p4(str) || b2.S(str) || d3.K3(str) || b2.E(str)) {
            m2.j("MicroMsg.PatMsgExtension", "cannot pat, talker %s", str);
            return false;
        }
        if (!d3.D4(str2) || d3.p4(str2) || b2.S(str2) || d3.K3(str2) || b2.E(str2)) {
            m2.j("MicroMsg.PatMsgExtension", "cannot pat, user %s", str2);
            return false;
        }
        if (!d3.A4(str) || (listM = s1.m(str)) == null || ((LinkedList) listM).contains(str2)) {
            return true;
        }
        m2.s("MicroMsg.PatMsgExtension", "chatroom %s members %s, not contain %s", str, listM, str2);
        return false;
    }

    public boolean da(long j16, long j17, String str) {
        st4 st4Var;
        m2.j("MicroMsg.PatMsgExtension", "delete svr pat msg (%d,%d)", Long.valueOf(j16), Long.valueOf(j17));
        i8 i8VarCh = g0.ch(str, j16);
        if (i8VarCh == null || i8VarCh.getMsgId() != j16 || j17 == 0) {
            return false;
        }
        rt4 rt4VarE = s0.e(i8VarCh.j());
        LinkedList linkedList = rt4VarE.f409277e;
        m2.j("MicroMsg.PatMsgExtension", "pat record list size %d", Integer.valueOf(linkedList.size()));
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                st4Var = null;
                break;
            }
            st4Var = (st4) it.next();
            if (st4Var.f410158i == j17) {
                break;
            }
        }
        if (st4Var == null) {
            return false;
        }
        linkedList.remove(st4Var);
        if (linkedList.isEmpty()) {
            g0.g7(i8VarCh.V0(), i8VarCh.getMsgId());
        } else {
            i8VarCh.g1(Ra(rt4VarE));
            i8VarCh.setType(922746929);
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(j16, i8VarCh, true);
        }
        return true;
    }

    public void fa(String str, long j16) {
        m2.j("MicroMsg.PatMsgExtension", "do revoke svr pat msg %d from talker %s", Long.valueOf(j16), str);
        tt4 tt4VarFa = ((r) n0.c(r.class)).fa(j16);
        if (tt4VarFa != null) {
            long j17 = tt4VarFa.f411047d;
            i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(str, j17);
            if (i8VarH2.P0() == j17) {
                m2.j("MicroMsg.PatMsgExtension", "revoke pat msg %d,%d", Long.valueOf(i8VarH2.getMsgId()), Long.valueOf(j16));
                da(i8VarH2.getMsgId(), j16, str);
            }
        }
    }

    public void ga(Pair pair, int i16, String str) {
        rt4 rt4VarE;
        st4 st4VarYa;
        m2.j("MicroMsg.PatMsgExtension", "do revoke local pat msg (%d,%d), talker:%s", pair.first, pair.second, str);
        i8 i8VarCh = g0.ch(str, ((Long) pair.first).longValue());
        if (i8VarCh == null || i8VarCh.getMsgId() != ((Long) pair.first).longValue() || (st4VarYa = ya((rt4VarE = s0.e(i8VarCh.j())), ((Long) pair.second).longValue())) == null) {
            return;
        }
        long j16 = st4VarYa.f410158i;
        if (j16 != 0) {
            m2.j("MicroMsg.PatMsgExtension", "do revoke sent pat msg %d, svrId %d", pair.first, Long.valueOf(j16));
            fe3.a aVar = new fe3.a(Fa(pair), ((Long) pair.first).longValue(), st4VarYa.f410158i, st4VarYa.f410156g, rt4VarE.f409276d);
            RevokePatActionReportStruct revokePatActionReportStruct = new RevokePatActionReportStruct();
            fe3.c cVar = this.f23254e;
            if (cVar != null && cVar.f228415e.equals(pair)) {
                revokePatActionReportStruct.f57088d = this.f23254e.f228412b;
            }
            revokePatActionReportStruct.f57089e = st4VarYa.f410156g;
            revokePatActionReportStruct.f57090f = System.currentTimeMillis();
            revokePatActionReportStruct.f57091g = revokePatActionReportStruct.b("UserName", st4VarYa.f410153d, true);
            revokePatActionReportStruct.f57092h = revokePatActionReportStruct.b("PattedUserName", st4VarYa.f410154e, true);
            revokePatActionReportStruct.f57093i = revokePatActionReportStruct.b("PatSuffix", p.a(st4VarYa.f410154e), true);
            if (d3.A4(rt4VarE.f409276d)) {
                revokePatActionReportStruct.f57094j = revokePatActionReportStruct.b("ChatRoomName", rt4VarE.f409276d, true);
            }
            revokePatActionReportStruct.f57095k = i16;
            revokePatActionReportStruct.f57097m = 1;
            aVar.f228403f = revokePatActionReportStruct;
            j1.d().g(aVar);
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_PAT_FIRST_REVOKE_BOOLEAN_SYNC;
            if (r2VarD.o(y2Var, true)) {
                j1.u().d().x(y2Var, Boolean.FALSE);
                ((t0) t0.f344539d).g(new k(this, rt4VarE));
                return;
            }
            return;
        }
        fe3.c cVar2 = this.f23254e;
        if (cVar2 == null || !cVar2.f228415e.equals(pair)) {
            return;
        }
        m2.j("MicroMsg.PatMsgExtension", "do revoke unsent pat msg (%d,%d)", pair.first, pair.second);
        this.f23255f.removeMessages(291, this.f23254e);
        SendPatActionReportStruct sendPatActionReportStruct = new SendPatActionReportStruct();
        fe3.c cVar3 = this.f23254e;
        sendPatActionReportStruct.f57295d = cVar3.f228412b;
        if (d3.A4(cVar3.f228413c)) {
            sendPatActionReportStruct.f57299h = sendPatActionReportStruct.b("ChatroomName", this.f23254e.f228413c, true);
        }
        sendPatActionReportStruct.f57301j = ((Long) pair.second).longValue() - ((l) ((de3.j) n0.c(de3.j.class))).sa(rt4VarE.f409276d, pair);
        sendPatActionReportStruct.f57303l = Na(this.f23254e.f228413c, pair) ? 1 : 0;
        sendPatActionReportStruct.f57304m = Ba(rt4VarE, ((Long) pair.second).longValue()) + 1;
        sendPatActionReportStruct.f57297f = sendPatActionReportStruct.b("Username", w1.s(), true);
        sendPatActionReportStruct.f57298g = sendPatActionReportStruct.b("PattedUserName", this.f23254e.f228414d, true);
        fe3.c cVar4 = this.f23254e;
        sendPatActionReportStruct.f57296e = cVar4.f228411a;
        sendPatActionReportStruct.f57305n = sendPatActionReportStruct.b("PatSuffix", p.a(cVar4.f228414d), true);
        sendPatActionReportStruct.f57306o = 1;
        sendPatActionReportStruct.f57307p = i16;
        sendPatActionReportStruct.f57308q = this.f23254e.f228416f ? 1 : 0;
        ma(sendPatActionReportStruct);
        sendPatActionReportStruct.k();
        sendPatActionReportStruct.o();
        m2.j("MicroMsg.PatMsgExtension", "delete unsent pat msg (%d,%d)", pair.first, pair.second);
        i8 i8VarCh2 = g0.ch(str, ((Long) pair.first).longValue());
        if (i8VarCh2 == null || i8VarCh2.getMsgId() != ((Long) pair.first).longValue()) {
            return;
        }
        rt4 rt4VarE2 = s0.e(i8VarCh2.j());
        LinkedList linkedList = rt4VarE2.f409277e;
        m2.j("MicroMsg.PatMsgExtension", "before delete, pat record list size %d", Integer.valueOf(linkedList.size()));
        st4 st4VarYa2 = ya(rt4VarE2, ((Long) pair.second).longValue());
        if (st4VarYa2 != null) {
            linkedList.remove(st4VarYa2);
            if (linkedList.isEmpty()) {
                g0.g7(i8VarCh2.V0(), i8VarCh2.getMsgId());
                return;
            }
            i8VarCh2.g1(Ra(rt4VarE2));
            i8VarCh2.setType(922746929);
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(((Long) pair.first).longValue(), i8VarCh2, true);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        j1.d().a(849, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        rt4 rt4VarE;
        st4 st4VarYa;
        rt4 rt4VarE2;
        st4 st4VarYa2;
        m2.j("MicroMsg.PatMsgExtension", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        fe3.b bVar = (fe3.b) n1Var;
        SendPatActionReportStruct sendPatActionReportStruct = bVar.f228410g;
        if (sendPatActionReportStruct != null) {
            sendPatActionReportStruct.f57300i = i17;
        }
        int i18 = ((wm5) bVar.f228407d.f66620a.f66594a).f413545h;
        m2.j("MicroMsg.PatMsgExtension", "onSceneEnd, pat scene %d", Integer.valueOf(i18));
        if (i16 == 0 && i17 == 0) {
            Pair pair = bVar.f228409f;
            com.tencent.mm.modelbase.o oVar = bVar.f228407d;
            com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
            String str2 = ((wm5) fVar).f413542e;
            String str3 = ((wm5) fVar).f413543f;
            if (i18 == 1) {
                String str4 = ((xm5) oVar.f66621b.f66604a).f414480e;
                boolean z16 = x8.f182599a;
                String str5 = str4 == null ? "" : str4;
                if (!x8.K0(str3)) {
                    try {
                        p.c(str3, "pat_user_suffix_content", str5);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.PatUserMMKV", e16, "", new Object[0]);
                    }
                    if (((Long) pair.first).longValue() > 0) {
                        i8 i8VarCh = g0.ch(str2, ((Long) pair.first).longValue());
                        if (i8VarCh != null && i8VarCh.getMsgId() == ((Long) pair.first).longValue() && (st4VarYa2 = ya((rt4VarE2 = s0.e(i8VarCh.j())), ((Long) pair.second).longValue())) != null) {
                            if (str3.equalsIgnoreCase(st4VarYa2.f410154e)) {
                                st4VarYa2.f410155f = Ka(str3, ((wm5) bVar.f228407d.f66620a.f66594a).f413542e);
                                i8VarCh.g1(Ra(rt4VarE2));
                                i8VarCh.setType(922746929);
                                ((u1) ((i3) j1.s(i3.class))).Ka().vb(((Long) pair.first).longValue(), i8VarCh, true);
                                m2.j("MicroMsg.PatMsgExtension", "update pat msg suffix %d, createTime %d", pair.first, pair.second);
                            } else {
                                m2.s("MicroMsg.PatMsgExtension", "update pat msg suffix %d, pattedUser (%s,%s) not match", pair.first, str3, st4VarYa2.f410154e);
                            }
                        }
                        if (!x8.K0(str5) && x8.K0((String) j1.u().d().m(y2.USERINFO_PAT_SUFFIX_STRING_SYNC, null))) {
                            r2 r2VarD = j1.u().d();
                            y2 y2Var = y2.USERINFO_PAT_SUFFIX_INTRO_BOOLEAN_SYNC;
                            if (r2VarD.o(y2Var, true)) {
                                j1.u().d().x(y2Var, Boolean.FALSE);
                                String strV0 = i8VarCh.V0();
                                String str6 = String.format(a3.f181960a.getResources().getString(R.string.f48499hg5), "<_wc_custom_link_ href='weixin://jump/setpat/'>", "</_wc_custom_link_>");
                                i8 i8Var = new i8();
                                i8Var.p1(0);
                                i8Var.G1(strV0);
                                i8Var.C1(3);
                                i8Var.g1(str6);
                                i8Var.h1(g9.m(strV0, System.currentTimeMillis() / 1000));
                                i8Var.setType(10000);
                                i8Var.i1(i8Var.F0());
                                g9.x(i8Var);
                                fe3.c cVar = this.f23254e;
                                if (cVar != null) {
                                    cVar.f228416f = true;
                                }
                            }
                        }
                    }
                    PatSuccessEvent patSuccessEvent = new PatSuccessEvent();
                    patSuccessEvent.f51953g.getClass();
                    patSuccessEvent.f51953g.getClass();
                    patSuccessEvent.f51953g.getClass();
                    patSuccessEvent.e();
                }
            } else {
                Map mapC = da.c(((xm5) oVar.f66621b.f66604a).f414479d, "sysmsg", null);
                int iD1 = mapC != null ? x8.D1((String) mapC.get(".sysmsg.pat.patsuffixversion"), 0) : 0;
                r4 r4Var = p.f23260a;
                try {
                    p.c(str3, "pat_user_suffix_version", Integer.valueOf(iD1));
                } catch (JSONException e17) {
                    m2.n("MicroMsg.PatUserMMKV", e17, "", new Object[0]);
                }
                long j16 = ((xm5) bVar.f228407d.f66621b.f66604a).f414481f;
                if (j16 != 0 && ((Long) pair.first).longValue() > 0) {
                    i8 i8VarCh2 = g0.ch(str2, ((Long) pair.first).longValue());
                    m2.j("MicroMsg.PatMsgExtension", "update pat msg %d, svrId %d", pair.first, Long.valueOf(j16));
                    if (i8VarCh2 != null && i8VarCh2.getMsgId() == ((Long) pair.first).longValue() && (st4VarYa = ya((rt4VarE = s0.e(i8VarCh2.j())), ((Long) pair.second).longValue())) != null) {
                        if (str3.equalsIgnoreCase(st4VarYa.f410154e)) {
                            st4VarYa.f410158i = j16;
                            if (i8VarCh2.P0() == 0) {
                                i8VarCh2.v1(j16);
                            }
                            i8VarCh2.g1(Ra(rt4VarE));
                            i8VarCh2.setType(922746929);
                            ((u1) ((i3) j1.s(i3.class))).Ka().vb(((Long) pair.first).longValue(), i8VarCh2, true);
                            m2.j("MicroMsg.PatMsgExtension", "update pat msg svrId %d, createTime %d", pair.first, pair.second);
                        } else {
                            m2.s("MicroMsg.PatMsgExtension", "update pat msg svrId %d, pattedUser (%s,%s) not match", pair.first, str3, st4VarYa.f410154e);
                        }
                    }
                }
            }
        } else {
            if (i18 == 1) {
                return;
            }
            co.a.makeText(a3.f181960a, a3.f181960a.getString(R.string.f46362to) + "(" + i16 + "," + i17 + ")", 0).show();
            String str7 = ((wm5) bVar.f228407d.f66620a.f66594a).f413542e;
            if (i17 != -22 && i17 != -44) {
                ((t0) t0.f344539d).g(new j(this, str7));
            }
        }
        if (sendPatActionReportStruct != null) {
            ma(sendPatActionReportStruct);
            sendPatActionReportStruct.k();
            sendPatActionReportStruct.o();
        }
    }

    public long sa(String str, Pair pair) {
        ArrayList arrayList = (ArrayList) ((u1) ((i3) j1.s(i3.class))).Ka().J1(str, ((Long) pair.second).longValue(), 1);
        if (!arrayList.isEmpty() && ((i8) arrayList.get(0)).getMsgId() > 0) {
            if (((i8) arrayList.get(0)).getType() != 922746929) {
                return ((i8) arrayList.get(0)).getCreateTime();
            }
            rt4 rt4VarE = s0.e(((i8) arrayList.get(0)).j());
            LinkedList linkedList = rt4VarE.f409277e;
            if (linkedList.size() == 0) {
                return 0L;
            }
            if (((Long) pair.first).longValue() != ((i8) arrayList.get(0)).getMsgId()) {
                return ((st4) linkedList.getLast()).f410156g;
            }
            int iBa = Ba(rt4VarE, ((Long) pair.second).longValue());
            if (iBa > 1) {
                return ((st4) linkedList.get(iBa - 1)).f410156g;
            }
        }
        return 0L;
    }

    public st4 ya(rt4 rt4Var, long j16) {
        Iterator it = rt4Var.f409277e.iterator();
        while (it.hasNext()) {
            st4 st4Var = (st4) it.next();
            if (st4Var.f410156g == j16) {
                return st4Var;
            }
        }
        return null;
    }
}
