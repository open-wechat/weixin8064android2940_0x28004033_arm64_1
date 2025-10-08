package md2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.pa;
import nt0.kc;
import pp2.qa;
import wq4.al2;
import wq4.jp1;
import wq4.jt1;
import wq4.kp1;
import wq4.zd2;

/* loaded from: classes.dex */
public final class x1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f304281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f304283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f304284g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304285h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f304286i;

    public x1(BaseFinderFeed baseFinderFeed, int i16, al2 al2Var, Context context, kotlin.jvm.internal.h0 h0Var, di5.a aVar) {
        this.f304281d = baseFinderFeed;
        this.f304282e = i16;
        this.f304283f = al2Var;
        this.f304284g = context;
        this.f304285h = h0Var;
        this.f304286i = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        kp1 kp1Var;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        int i17 = this.f304282e;
        al2 al2Var = this.f304283f;
        Context context = this.f304284g;
        BaseFinderFeed baseFinderFeed = this.f304281d;
        if (numValueOf != null && numValueOf.intValue() == 99) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.q1 q1Var = yc2.q1.S1;
            oh5.l[] lVarArr = new oh5.l[3];
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            lVarArr[0] = new oh5.l("liveId", String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null));
            lVarArr[1] = new oh5.l("feedId", String.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId()));
            lVarArr[2] = new oh5.l("panel_sence", i17 != 1005 ? "4" : "2");
            qa.j5(qaVar, q1Var, ph5.c1.k(lVarArr), al2Var != null ? al2Var.getString(1) : null, String.valueOf(al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null), null, null, false, 112, null);
            ma5.g gVarJ = new rb2.m0(baseFinderFeed.getFeedObject().getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), 1, 0, this.f304283f, 3).j();
            gVarJ.H(new w1(context, this.f304286i));
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context);
        } else if (numValueOf != null && numValueOf.intValue() == 101) {
            FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
            if (feedObject != null) {
                al2 al2Var2 = this.f304283f;
                Context context2 = this.f304284g;
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar2 = (qa) mVarC2;
                yc2.q1 q1Var2 = yc2.q1.T1;
                oh5.l[] lVarArr2 = new oh5.l[3];
                jp1 liveInfo2 = baseFinderFeed.getFeedObject().getLiveInfo();
                lVarArr2[0] = new oh5.l("liveid", String.valueOf(liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null));
                lVarArr2[1] = new oh5.l("feedid", ah0.v.t(baseFinderFeed.getFeedObject().getFeedObject().getId()));
                lVarArr2[2] = new oh5.l("panel_sence", i17 != 1005 ? "4" : "2");
                qa.j5(qaVar2, q1Var2, ph5.c1.k(lVarArr2), al2Var2 != null ? al2Var2.getString(1) : null, String.valueOf(al2Var2 != null ? Integer.valueOf(al2Var2.getInteger(5)) : null), null, null, false, 112, null);
                bv4.m mVarC3 = bv4.n0.c(pa.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                pa paVar = (pa) mVarC3;
                jp1 liveInfo3 = feedObject.getLiveInfo();
                long j16 = liveInfo3 != null ? liveInfo3.getLong(0) : 0L;
                String username = feedObject.getUsername();
                if (username == null) {
                    username = "";
                }
                ((dz0.d2) paVar).Hb(context2, al2Var2, j16, username, null, 62, feedObject);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 403) {
            dz0.qa qaVar3 = (dz0.qa) bv4.n0.c(dz0.qa.class);
            jt1 jt1Var = new jt1();
            jt1Var.set(4, Long.valueOf(kc.a()));
            jt1Var.set(3, 8);
            ((f12.a1) qaVar3).sb(context, jt1Var);
            bv4.m mVarC4 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            qa.j5((qa) mVarC4, yc2.q1.N2, ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "8")), al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
        } else if (numValueOf != null && numValueOf.intValue() == 211) {
            zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            String string = (object_extend == null || (kp1Var = (kp1) object_extend.getCustom(14)) == null) ? null : kp1Var.getString(0);
            if (string == null || string.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "clickInnerData but innerUrl is null", null);
            } else {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", string);
                intent.putExtra("convertActivityFromTranslucent", true);
                oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = (com.tencent.mm.ui.widget.dialog.i1) this.f304285h.f292782d;
        if (i1Var != null) {
            i1Var.t();
        }
    }
}
