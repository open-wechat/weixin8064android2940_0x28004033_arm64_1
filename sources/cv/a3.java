package cv;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedList;
import tq4.lf;

/* loaded from: classes12.dex */
public final class a3 {

    /* renamed from: d */
    public static boolean f206172d;

    /* renamed from: e */
    public static boolean f206173e;

    /* renamed from: g */
    public static Boolean f206175g;

    /* renamed from: a */
    public static final a3 f206169a = new a3();

    /* renamed from: b */
    public static final oh5.g f206170b = oh5.h.a(w2.f206358d);

    /* renamed from: c */
    public static final boolean f206171c = m0.f206268a.b();

    /* renamed from: f */
    public static boolean f206174f = true;

    static {
        if (com.tencent.mm.sdk.platformtools.a3.q() && rg0.j1.h() && rg0.j1.a()) {
            ((rd5.t0) rd5.t0.f344539d).a(s2.f206323d);
        }
    }

    public final com.tencent.wechat.mm.biz.v0 a(com.tencent.mm.storage.y0 info, boolean z16) {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.wechat.mm.biz.v0 v0Var = new com.tencent.wechat.mm.biz.v0();
        v0Var.f203563f = info.field_talker;
        v0Var.f203564g = info.field_msgSvrId;
        v0Var.f203565h = info.field_createTime;
        v0Var.f203566i = info.field_isValidExposed ? 2 : info.field_isRead == 1 ? 1 : 0;
        v0Var.f203567m = 0;
        v0Var.f203568n = (info.field_bitFlag & 1) != 0;
        v0Var.f203569o = info.field_isExpand;
        v0Var.f203570p = info.field_hasShow != 1 && z16;
        v0Var.f203571q = z16;
        v0Var.f203578x = info.field_msgId;
        v0Var.f203572r = info.field_rankSessionId;
        v0Var.B = info.field_originBitFlag;
        com.tencent.wechat.mm.biz.y0 y0Var = new com.tencent.wechat.mm.biz.y0();
        LinkedList<rn0.q0> linkedList = ((rn0.p0) ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(info.field_msgId, info.field_content)).f347349i;
        if (linkedList != null) {
            for (rn0.q0 q0Var : linkedList) {
                kotlin.jvm.internal.o.d(q0Var);
                com.tencent.wechat.mm.biz.x0 x0Var = new com.tencent.wechat.mm.biz.x0();
                String str = q0Var.f347508d;
                if (str == null) {
                    str = "";
                }
                x0Var.f203611d = str;
                String str2 = q0Var.f347509e;
                if (str2 == null) {
                    str2 = "";
                }
                x0Var.f203612e = str2;
                x0Var.f203613f = q0Var.f347512h;
                String str3 = q0Var.f347513i;
                if (str3 == null) {
                    str3 = "";
                }
                x0Var.f203614g = str3;
                String str4 = q0Var.D;
                if (str4 == null) {
                    str4 = "";
                }
                x0Var.f203615h = str4;
                String str5 = q0Var.f347515n;
                if (str5 == null) {
                    str5 = "";
                }
                x0Var.f203616i = str5;
                x0Var.f203617m = q0Var.f347516o;
                x0Var.f203618n = q0Var.f347519q;
                String str6 = q0Var.f347530z;
                if (str6 == null) {
                    str6 = "";
                }
                x0Var.f203619o = str6;
                x0Var.f203621q = q0Var.C;
                x0Var.f203622r = q0Var.I == 1;
                String str7 = q0Var.G;
                if (str7 == null) {
                    str7 = "";
                }
                x0Var.f203623s = str7;
                x0Var.f203624t = q0Var.E;
                x0Var.f203625u = q0Var.F;
                String str8 = q0Var.P;
                if (str8 == null) {
                    str8 = "";
                }
                x0Var.f203626v = str8;
                String str9 = q0Var.Q;
                if (str9 == null) {
                    str9 = "";
                }
                x0Var.f203627w = str9;
                String str10 = q0Var.R;
                if (str10 == null) {
                    str10 = "";
                }
                x0Var.f203628x = str10;
                x0Var.f203629y = q0Var.S;
                AbstractCollection arrayList = q0Var.f347527x0;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                x0Var.f203630z.addAll(arrayList);
                x0Var.A = q0Var.f347529y0;
                String str11 = q0Var.T;
                x0Var.B = str11 != null ? str11 : "";
                x0Var.C = q0Var.U == 1;
                x0Var.F = q0Var.W;
                x0Var.G = q0Var.Y;
                y0Var.f203647d.add(x0Var);
            }
        }
        v0Var.f203562e = y0Var;
        return v0Var;
    }

    public final com.tencent.wechat.mm.biz.r0 b() {
        if (f206172d) {
            return com.tencent.wechat.mm.biz.r0.f203461b;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBizMsgBridge", "getBizDynamicCardMrg hasInit=" + f206172d, null);
        return null;
    }

    public final com.tencent.wechat.mm.biz.c0 c() {
        if (f206172d) {
            return com.tencent.wechat.mm.biz.c0.f203086b;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBizMsgBridge", "getBizManagerInstance hasInit=" + f206172d, null);
        return null;
    }

    public final synchronized void d() {
        if (f206172d) {
            return;
        }
        w0 w0Var = w0.f206343a;
        if (!w0Var.j()) {
            StringBuilder sb6 = new StringBuilder("init but not use aff ");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlutterBizMsgBridge", sb6.toString(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterBizMsgBridge", "init resetData= " + f206175g, null);
        ((s01.f) ((y20.i) bv4.n0.c(y20.i.class))).aa();
        com.tencent.wechat.mm.biz.o0.f203345a = q.class;
        com.tencent.wechat.mm.biz.o0.f203346b = u.class;
        f0.f206213d.alive();
        if (w0Var.i().i("biz_time_line_finder_display_breathing_light", false)) {
            com.tencent.wechat.mm.biz.c0.f203086b.d(e0.f206203a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDigestHelper", "init finder live dot, switch is off", null);
        }
        com.tencent.wechat.iam.biz.y yVar = gk1.h.f247862a;
        if (gk1.n.f247871a.a()) {
            gk1.h.f247862a.d("biz_publish_personal_center_event", gk1.g.f247861a);
        }
        String strI = w6.i(q7.b("biz_persist"), false);
        String strJ = rg0.j1.b().j();
        if (!w6.k(strI)) {
            w6.v(strI);
        }
        if5.a aVar = new if5.a();
        aVar.f269787d = false;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        aVar.f269788e = false;
        Boolean bool = f206175g;
        aVar.f269789f = bool != null ? bool.booleanValue() : false;
        aVar.f269790g = f206171c;
        aVar.f269791h = w0.f206350h;
        aVar.f269792i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_time_empty_list_resort, 0) == 1;
        aVar.f269794n = false;
        aVar.f269793m = true;
        nt0.v0 v0Var = nt0.x0.f314531a;
        aVar.f269795o = v0Var.a().n("BizTLRecommendFeedsEnterBoxFilter", 0) == 1;
        aVar.f269796p = v0Var.a().n("BizTLRecommendFeedsOutBoxPullFeedsControlSwitch", 0);
        com.tencent.wechat.mm.biz.c0 c0Var = com.tencent.wechat.mm.biz.c0.f203086b;
        c0Var.n(strI, strJ, lf.f366626g, aVar, t2.f206330a);
        if5.l lVar = new if5.l();
        lVar.f269858d = w0Var.g();
        lVar.f269859e = w0Var.i().n("lift_read_area_size", 0);
        String strT = w0Var.i().t("history_box_wording", "");
        kotlin.jvm.internal.o.f(strT, "decodeString(...)");
        lVar.f269860f = strT;
        lVar.f269861g = w0Var.i().p("resort_scene_bit_switch", 0L);
        lVar.f269862h = w0Var.i().n("resort_blocked_when_client_running_back", 0);
        lVar.f269863i = v0Var.a().n("BizTLRecommendFeedsBatchWithBizMsgResort", 0);
        lVar.f269864m = v0Var.a().n("BizTLRecommendFeedsOutBoxPullFeedsNeedUplineCard", 0);
        c0Var.G(1, lVar, u2.f206335a);
        f206172d = true;
    }

    public final void e(String type, String xml) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(xml, "xml");
        if (!f206172d) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBizMsgBridge", "onReceiveXmlPush hasInit=" + f206172d, null);
        } else {
            if (!w0.f206343a.j()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlutterBizMsgBridge", "onReceiveXmlPush but not use aff. discard this msg", null);
                return;
            }
            if (com.tencent.mm.sdk.platformtools.a0.c()) {
                d();
            }
            com.tencent.wechat.mm.biz.c0.f203086b.y(type, xml, x2.f206364a);
        }
    }
}
