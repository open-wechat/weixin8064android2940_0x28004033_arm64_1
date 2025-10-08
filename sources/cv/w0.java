package cv;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import com.tencent.pigeon.biz_base.BizArticleInfo;
import com.tencent.pigeon.biz_base.ContactInfo;
import java.util.LinkedList;
import r53.i3;
import wq4.o23;
import wq4.p23;
import wq4.sg3;
import wq4.tg3;
import wq4.yj6;
import yt.h3;

/* loaded from: classes12.dex */
public final class w0 {

    /* renamed from: a */
    public static final w0 f206343a;

    /* renamed from: b */
    public static final oh5.g f206344b;

    /* renamed from: c */
    public static final oh5.g f206345c;

    /* renamed from: d */
    public static final int f206346d;

    /* renamed from: e */
    public static final int f206347e;

    /* renamed from: f */
    public static final int f206348f;

    /* renamed from: g */
    public static final int f206349g;

    /* renamed from: h */
    public static final boolean f206350h;

    /* renamed from: i */
    public static final boolean f206351i;

    /* renamed from: j */
    public static final int f206352j;

    /* renamed from: k */
    public static final int f206353k;

    /* renamed from: l */
    public static final int f206354l;

    /* renamed from: m */
    public static Integer f206355m;

    static {
        w0 w0Var = new w0();
        f206343a = w0Var;
        f206344b = oh5.h.a(t0.f206326d);
        f206345c = oh5.h.a(v0.f206337d);
        oh5.g gVarA = oh5.h.a(o0.f206294d);
        r4 r4VarI = w0Var.i();
        xi1.a0 a0Var = xi1.a0.f423968a;
        boolean z16 = true;
        f206346d = r4VarI.n("BizTimeLineOpenFlutter", !a0Var.a() ? -1 : 1);
        f206347e = w0Var.i().n("BizTimeLineUserAff", !a0Var.a() ? -1 : 1);
        f206348f = w0Var.i().n("BizTimeLineOpenDynamicCardToast", !a0Var.a() ? -1 : 1);
        f206349g = w0Var.i().n("BizTimeLineOpenDynamicCard", a0Var.a() ? 1 : -1);
        if (w0Var.i().n("bizForceDisableNewMsgDirect", 0) != 1 && !((Boolean) ((oh5.n) gVarA).getValue()).booleanValue()) {
            z16 = false;
        }
        f206350h = z16;
        f206351i = w0Var.i().h("BizTimeLineShowRedPacketCover");
        f206352j = w0Var.i().n("BizHoldSecAfterUserLeaveForReport", 0);
        f206353k = w0Var.i().n("BizTimeLineFinderInfo", 0);
        f206354l = w0Var.i().n("BizTimeLineReportArticleJumpPathDepth", 0);
    }

    public final boolean a() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_conversation_list_v2_android, 0) == 1;
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "start fetch contact msg digest", null);
        o23 o23Var = new o23();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 29891;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/getbizlatestitemlist";
        lVar.f66574a = o23Var;
        lVar.f66575b = new p23();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(p0.f206301a);
    }

    public final void c(LinkedList usernameList) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "fetchContactSvrImpl usernameList:" + usernameList, null);
        sg3 sg3Var = new sg3();
        sg3Var.f409854d = usernameList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 29189;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/getusercontactlist";
        lVar.f66574a = sg3Var;
        lVar.f66575b = new tg3();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(q0.f206306a);
    }

    public final byte[] d() {
        return i().j("BizAudioFeedsInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.pigeon.biz_base.BizNotifyTipsInfo e() {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cv.w0.e():com.tencent.pigeon.biz_base.BizNotifyTipsInfo");
    }

    public final ContactInfo f(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(userName, true);
        if (d3VarN != null) {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            return new ContactInfo(userName, nt0.x1.c(userName), Boolean.valueOf(d3VarN.u2()), Boolean.valueOf(d3VarN.z2()));
        }
        Boolean bool = Boolean.FALSE;
        return new ContactInfo(userName, null, bool, bool, 2, null);
    }

    public final int g() {
        if (f206355m == null) {
            f206355m = Integer.valueOf(i().n("BizResortV2ControlFlag", 3));
        }
        Integer num = f206355m;
        kotlin.jvm.internal.o.d(num);
        return num.intValue();
    }

    public final int h() {
        return i().n("key_biz_expt_report_list_rank_wait_cnt", 0);
    }

    public final r4 i() {
        return (r4) f206344b.getValue();
    }

    public final boolean j() {
        return ((av.a2) ((h3) bv4.n0.c(h3.class))).sa();
    }

    public final int k() {
        return i().n("key_biz_prod_report_list_rank_wait_cnt", 0);
    }

    public final yj6 l() {
        yj6 yj6Var = new yj6();
        yj6Var.f415280d = i().n("biz_time_line_valid_expose_area_ratio", 0);
        yj6Var.f415281e = i().n("biz_time_line_valid_expose_time_ms", 0);
        yj6Var.f415282f = i().n("biz_time_line_extra_calc_expose_time_ms", 0);
        yj6Var.f415283g = i().n("biz_time_line_new_valid_expose_time_ms", 0);
        return yj6Var;
    }

    public final boolean m() {
        return (g() & 256) != 0;
    }

    public final void n(BizArticleInfo info, Context context) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "onWebViewClick = %d", Long.valueOf(jCurrentTimeMillis));
        Intent intent = new Intent();
        Long openScene = info.getOpenScene();
        kotlin.jvm.internal.o.d(openScene);
        int iLongValue = (int) openScene.longValue();
        Long subScene = info.getSubScene();
        kotlin.jvm.internal.o.d(subScene);
        int iLongValue2 = (int) subScene.longValue();
        intent.putExtra("message_id", info.getMsgId());
        intent.putExtra("srcUsername", info.getUserName());
        intent.putExtra("srcDisplayname", info.getNickName());
        intent.putExtra("geta8key_username", info.getUserName());
        intent.putExtra("geta8key_scene", 56);
        intent.putExtra(com.tencent.mm.ui.x2.f199141j, info.getItemShowType());
        intent.putExtra("start_activity_time", jCurrentTimeMillis);
        Bundle bundle = new Bundle();
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(info.getUserName(), true);
        bundle.putInt("snsWebSource", (d3VarN == null || !d3VarN.o2()) ? 0 : 4);
        intent.putExtra("msg_id", info.getMsgId());
        intent.putExtra("msg_talker", info.getUserName());
        intent.putExtra("KPublisherId", "msg_" + info.getMsgId());
        intent.putExtra("pre_username", info.getUserName());
        Long bizSessionId = info.getBizSessionId();
        intent.putExtra("kBizSessionId", bizSessionId != null ? Integer.valueOf((int) bizSessionId.longValue()) : null);
        intent.putExtra("prePublishId", "msg_" + info.getSvrId());
        intent.putExtra("preUsername", info.getUserName());
        intent.putExtra("preChatName", info.getUserName());
        intent.putExtra("preChatTYPE", 7);
        intent.putExtra("preMsgIndex", info.getPosInCard());
        String userName = info.getUserName();
        Bundle bundle2 = new Bundle();
        bundle2.putString("share_report_pre_msg_url", info.getUrl());
        bundle2.putString("share_report_pre_msg_title", info.getTitle());
        bundle2.putString("share_report_pre_msg_icon_url", info.getCoverUrl());
        bundle2.putString("share_report_pre_msg_appid", "");
        bundle2.putInt("share_report_from_scene", 5);
        bundle2.putString("share_report_biz_username", userName);
        intent.putExtras(bundle2);
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("message_index", info.getPosInCard());
        intent.putExtra("from_scence", 1);
        intent.putExtra("mode", 1);
        String rankSessionId = info.getRankSessionId();
        String url = info.getUrl();
        kotlin.jvm.internal.o.d(url);
        int i16 = (int) (jCurrentTimeMillis / 1000);
        Long pos = info.getPos();
        int iLongValue3 = pos != null ? (int) pos.longValue() : -1;
        Long bizFinderEnterId = info.getBizFinderEnterId();
        String strC = rn0.f0.c(url, iLongValue, iLongValue2, i16, null, "", iLongValue3, bizFinderEnterId != null ? (int) bizFinderEnterId.longValue() : -1, rankSessionId, info.getJumpPaths(), f206354l);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterHelper", "openUrl:%s", strC);
        intent.putExtra("rawUrl", strC);
        intent.putExtra("webpageTitle", info.getTitle());
        intent.putExtra("thumbUrl", info.getCoverUrl());
        intent.addFlags(536870912);
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        Long itemShowType = info.getItemShowType();
        kotlin.jvm.internal.o.d(itemShowType);
        if (((rj1.f0) uVar).M(context, strC, (int) itemShowType.longValue(), true, iLongValue, iLongValue2, intent)) {
            return;
        }
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
