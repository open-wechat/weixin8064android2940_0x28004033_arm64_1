package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.ForwardReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.i8;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import rg0.j1;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a */
    public static final b f196123a = new b();

    /* renamed from: b */
    public static String f196124b = "";

    /* renamed from: c */
    public static String f196125c = "";

    /* renamed from: d */
    public static int f196126d;

    /* renamed from: e */
    public static int f196127e;

    public static final void c(Long l16, Long l17, Integer num, Integer num2, Integer num3, Boolean bool) {
        ForwardReportStruct forwardReportStruct = new ForwardReportStruct();
        forwardReportStruct.f55395e = l17 != null ? l17.longValue() : 0L;
        forwardReportStruct.f55394d = l16 != null ? l16.longValue() : 0L;
        forwardReportStruct.f55396f = num != null ? num.intValue() : 0;
        forwardReportStruct.f55397g = num2 != null ? num2.intValue() : 0L;
        forwardReportStruct.f55398h = num3 != null ? num3.intValue() : 0L;
        forwardReportStruct.f55399i = kotlin.jvm.internal.o.b(bool, Boolean.TRUE) ? 1 : 0;
        forwardReportStruct.k();
        Integer numValueOf = Integer.valueOf(forwardReportStruct.g());
        String strN = forwardReportStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.ForwardReportHelper", "report%s %s", numValueOf, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }

    public static final void d(int i16, String str) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("forward_recent_order", Integer.valueOf(i16));
        lVarArr[1] = new oh5.l("forward_sid", f196124b);
        if (str == null) {
            str = "";
        }
        lVarArr[2] = new oh5.l("click_username", str);
        ((kq1.a) vVar).yc("remove_recent_frowrad_chats", "view_clk", ph5.c1.j(lVarArr), 32337);
    }

    public static final void e(int i16, String str) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("forward_recent_order", Integer.valueOf(i16));
        lVarArr[1] = new oh5.l("forward_sid", f196124b);
        if (str == null) {
            str = "";
        }
        lVarArr[2] = new oh5.l("click_username", str);
        ((kq1.a) vVar).yc("remove_recent_frowrad_chats", "view_exp", ph5.c1.j(lVarArr), 32337);
    }

    public static final void f(int i16, String str) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("forward_sid", f196124b);
        lVarArr[1] = new oh5.l("forward_del_sid", f196125c);
        if (str == null) {
            str = "";
        }
        lVarArr[2] = new oh5.l("click_username", str);
        ((kq1.a) vVar).yc("forward_real_del", "view_clk", ph5.c1.j(lVarArr), 32337);
    }

    public static final void g() {
        f196124b = z2.a(j1.b().j()) + kc.c();
    }

    public static final void h() {
        f196125c = z2.a(j1.b().j()) + kc.c();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("forward_del_bnt", "view_clk", ph5.c1.j(new oh5.l("forward_sid", f196124b), new oh5.l("forward_del_sid", f196125c)), 32337);
    }

    public final String a(String str, cn.a aVar) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        c45.b bVar;
        if (aVar == null) {
            return "";
        }
        sn0.f0 f0Var = sn0.g0.U0;
        int i16 = aVar.f25376d;
        int integer = 0;
        i8 i8VarN = f0Var.n(aVar.getString(i16 + 1), aVar.getLong(i16 + 0));
        if (i8VarN != null && i8VarN.getMsgId() > 0) {
            return b(i8VarN);
        }
        if (aVar instanceof ky4.b) {
            ky4.b bVar2 = (ky4.b) aVar;
            LinkedList linkedListM = bVar2.m();
            if (linkedListM == null) {
                return "";
            }
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListM, 10));
            Iterator it = linkedListM.iterator();
            while (it.hasNext()) {
                arrayList.add(f196123a.b(sn0.g0.U0.n(bVar2.getString(bVar2.f25376d + 1), ((Number) it.next()).longValue())));
            }
            return ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
        }
        ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).getClass();
        Iterator it5 = c45.g.f19560a.iterator();
        while (true) {
            if (!it5.hasNext()) {
                bVar = null;
                break;
            }
            bVar = (c45.b) it5.next();
            if (kotlin.jvm.internal.o.b(aVar.getClass(), bVar.h())) {
                break;
            }
        }
        int iG = bVar != null ? bVar.g() : 0;
        if (iG == 49) {
            ym4.j jVar = new ym4.j();
            if (str == null) {
                str = "";
            }
            jVar.fromXml(str, "");
            integer = jVar.getInteger(jVar.f437858d + 6);
        }
        return "{\"msg_type\": " + iG + "; \"inner_msg_type\": " + integer + "; \"send_time\": " + kc.c() + '}';
    }

    public final String b(i8 i8Var) {
        int integer;
        if (i8Var == null) {
            return "{\"msg_type\": 0; \"inner_msg_type\": 0; \"send_time\": 0}";
        }
        int type = i8Var.getType();
        if (i8Var.n2()) {
            ym4.j jVar = new ym4.j();
            String strJ = i8Var.j();
            if (strJ == null) {
                strJ = "";
            }
            jVar.fromXml(strJ);
            integer = jVar.getInteger(jVar.f437858d + 6);
            type = 49;
        } else {
            integer = 0;
        }
        return "{\"msg_type\": " + type + "; \"inner_msg_type\": " + integer + "; \"send_time\": " + i8Var.getCreateTime() + '}';
    }
}
