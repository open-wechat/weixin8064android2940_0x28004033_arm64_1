package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class u00 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f127958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m10 f127960f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMActivity f127961g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127962h;

    public u00(boolean z16, c75.s0 s0Var, m10 m10Var, MMActivity mMActivity, BaseFinderFeed baseFinderFeed) {
        this.f127958d = z16;
        this.f127959e = s0Var;
        this.f127960f = m10Var;
        this.f127961g = mMActivity;
        this.f127962h = baseFinderFeed;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        MMActivity mMActivity = this.f127961g;
        boolean z16 = this.f127958d;
        if (integer != 0) {
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "modifyFeedBullet: isClose = " + z16 + ", resultCode = " + ret.getInteger(1), null);
            tw4.u7.h(mMActivity, mMActivity.getResources().getString(z16 ? R.string.f47283cv2 : R.string.cwd));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "modifyFeedBullet: isClose = " + z16 + ", success", null);
        c75.s0 s0Var = this.f127959e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        lVarArr[1] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr[2] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        BaseFinderFeed baseFinderFeed = this.f127960f.f127065e;
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        lVarArr[4] = new oh5.l("playpercent", Integer.valueOf(finderVideoLayout != null ? finderVideoLayout.getPlayPercent() : 0));
        lVarArr[5] = new oh5.l("login_mode", 1);
        lVarArr[6] = new oh5.l("screen_type", 2);
        lVarArr[7] = new oh5.l(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Integer.valueOf(!z16 ? 1 : 0));
        ((kq1.a) vVar).Qb("finder_barrage_comments_switch", null, ph5.c1.j(lVarArr), 1, false);
        ah0.v.V(new t00(this.f127958d, this.f127962h, this.f127960f, this.f127959e, this.f127961g));
        tw4.u7.h(mMActivity, mMActivity.getResources().getString(z16 ? R.string.f47284cv3 : R.string.cwe));
    }
}
