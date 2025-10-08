package md2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import pp2.qa;
import wq4.al2;
import wq4.jp1;
import wq4.kp1;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class e2 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f304009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f304010e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f304011f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f304012g;

    public e2(BaseFinderFeed baseFinderFeed, Context context, al2 al2Var, int i16) {
        this.f304009d = baseFinderFeed;
        this.f304010e = context;
        this.f304011f = al2Var;
        this.f304012g = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        boolean z16;
        kp1 kp1Var;
        k4 k4Var = k4.f304092a;
        BaseFinderFeed baseFinderFeed = this.f304009d;
        b32.s1 contact = baseFinderFeed.getContact();
        String str = contact != null ? contact.field_username : null;
        Context context = this.f304010e;
        if (wk5.i0.o(str, np2.c.e(context), false, 2, null)) {
            z16 = true;
        } else {
            j4 j4Var = j4.f304079a;
            boolean zC = j4Var.C(baseFinderFeed);
            al2 al2Var = this.f304011f;
            if (zC) {
                kotlin.jvm.internal.o.d(g4Var);
                j4Var.a(g4Var);
                bv4.m mVarC = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.w4((qa) mVarC, yc2.r1.L2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "8")), al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
            }
            int i16 = this.f304012g;
            if (i16 != 3 && i16 != 1) {
                g4Var.g(99, context.getString(R.string.gyz), R.raw.finder_live_dislike);
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar = (qa) mVarC2;
                yc2.r1 r1Var = yc2.r1.L1;
                oh5.l[] lVarArr = new oh5.l[4];
                jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
                lVarArr[0] = new oh5.l("liveId", String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null));
                lVarArr[1] = new oh5.l("feedId", String.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId()));
                lVarArr[2] = new oh5.l("panel_sence", i16 == 1005 ? "2" : "4");
                lVarArr[3] = new oh5.l("sessionBuffer", baseFinderFeed.c0());
                qa.w4(qaVar, r1Var, ph5.c1.k(lVarArr), al2Var != null ? al2Var.getString(1) : null, String.valueOf(al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null), null, null, false, 112, null);
            }
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa qaVar2 = (qa) mVarC3;
            yc2.r1 r1Var2 = yc2.r1.M1;
            oh5.l[] lVarArr2 = new oh5.l[3];
            jp1 liveInfo2 = baseFinderFeed.getFeedObject().getLiveInfo();
            lVarArr2[0] = new oh5.l("liveid", String.valueOf(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null));
            z16 = true;
            lVarArr2[1] = new oh5.l("feedid", ah0.v.t(baseFinderFeed.getFeedObject().getFeedObject().getId()));
            lVarArr2[2] = new oh5.l("panel_sence", i16 != 1005 ? "4" : "2");
            qa.w4(qaVar2, r1Var2, ph5.c1.k(lVarArr2), al2Var != null ? al2Var.getString(1) : null, String.valueOf(al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null), null, null, false, 112, null);
            g4Var.g(101, context.getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        String string = (object_extend == null || (kp1Var = (kp1) object_extend.getCustom(14)) == null) ? null : kp1Var.getString(0);
        if ((string == null || string.length() == 0) ? z16 : false) {
            return;
        }
        g4Var.g(211, "\u7edf\u8ba1(\u5185\u90e8)", R.raw.icons_outlined_more2);
    }
}
