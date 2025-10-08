package md2;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.LiveAudienceCommodityLogStruct;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f304023a = new f();

    public final void a(String str, String str2) {
        LiveAudienceCommodityLogStruct liveAudienceCommodityLogStruct = new LiveAudienceCommodityLogStruct();
        liveAudienceCommodityLogStruct.p(str);
        liveAudienceCommodityLogStruct.q(wk5.i0.r(str2, ",", ";", false));
        liveAudienceCommodityLogStruct.k();
    }

    public final void b(String coupon_id, String noticeid, int i16) {
        kotlin.jvm.internal.o.g(coupon_id, "coupon_id");
        kotlin.jvm.internal.o.g(noticeid, "noticeid");
        lf0.g gVar = new lf0.g();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.h("finderuin", np2.c.e(context));
        gVar.h("coupon_id", coupon_id);
        gVar.h("noticeid", noticeid);
        gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        a("click_get_coupon_btn_after_reserve", string);
    }

    public final void c(String coupon_id, String noticeid, int i16) {
        kotlin.jvm.internal.o.g(coupon_id, "coupon_id");
        kotlin.jvm.internal.o.g(noticeid, "noticeid");
        lf0.g gVar = new lf0.g();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.h("finderuin", np2.c.e(context));
        gVar.h("coupon_id", coupon_id);
        gVar.h("noticeid", noticeid);
        gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        a("expose_get_coupon_btn_after_reserve", string);
    }

    public final void d(String coupon_id, String noticeid, boolean z16) {
        kotlin.jvm.internal.o.g(coupon_id, "coupon_id");
        kotlin.jvm.internal.o.g(noticeid, "noticeid");
        lf0.g gVar = new lf0.g();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.h("finderuin", np2.c.e(context));
        gVar.h("coupon_id", coupon_id);
        gVar.h("noticeid", noticeid);
        gVar.o("ui_position", z16 ? 2 : 1);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        a("click_get_coupon_btn_after_reserve_of_profile", string);
    }

    public final void e(String coupon_id, String noticeid, boolean z16) {
        kotlin.jvm.internal.o.g(coupon_id, "coupon_id");
        kotlin.jvm.internal.o.g(noticeid, "noticeid");
        lf0.g gVar = new lf0.g();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.h("finderuin", np2.c.e(context));
        gVar.h("coupon_id", coupon_id);
        gVar.h("noticeid", noticeid);
        gVar.o("ui_position", z16 ? 2 : 1);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        a("expose_get_coupon_btn_after_reserve_of_profile", string);
    }
}
