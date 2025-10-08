package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class qy {

    /* renamed from: o, reason: collision with root package name */
    public static final long f103012o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f103013p = 0;

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f103014a;

    /* renamed from: b, reason: collision with root package name */
    public final yx f103015b;

    /* renamed from: c, reason: collision with root package name */
    public final or f103016c;

    /* renamed from: d, reason: collision with root package name */
    public final int f103017d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderTimelineFeedLoader f103018e;

    /* renamed from: f, reason: collision with root package name */
    public final String f103019f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f103020g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f103021h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f103022i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f103023j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f103024k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f103025l;

    /* renamed from: m, reason: collision with root package name */
    public dy f103026m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f103027n;

    static {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        f103012o = z17 ? 30000L : 300000L;
    }

    public qy(MMActivity context, yx presenter, or orVar, int i16, FinderTimelineFeedLoader feedLoader) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f103014a = context;
        this.f103015b = presenter;
        this.f103016c = orVar;
        this.f103017d = i16;
        this.f103018e = feedLoader;
        this.f103019f = "FinderTimelinePresenterHelper#" + i16;
        this.f103020g = oh5.h.a(fy.f100909d);
        this.f103022i = true;
        this.f103023j = true;
        this.f103027n = oh5.h.a(gy.f100991d);
    }

    public static final void a(qy qyVar) {
        qyVar.m();
        dy dyVar = qyVar.f103026m;
        if (dyVar != null) {
            qyVar.e().removeCallbacks(dyVar);
        }
        qyVar.f103026m = new dy(new WeakReference(qyVar));
        qyVar.e().postDelayed(qyVar.f103026m, f103012o);
    }

    public static final void b(qy qyVar, String str) {
        qyVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, str + " requestPoiDialog,hasShowPoiRequestDialog=" + qyVar.f103025l, null);
        if (qyVar.f103025l) {
            return;
        }
        qyVar.f103025l = true;
        qyVar.j();
    }

    public static void g(qy qyVar, String str, int i16, ay ayVar, sf2.h5 h5Var, long j16, int i17, Object obj) {
        if ((i17 & 16) != 0) {
            j16 = 200;
        }
        qyVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, str + " notifyFinish with reason=" + i16 + ", loaderType=" + ayVar + ", lbsSameCityPageType=" + h5Var, null);
        or orVar = qyVar.f103016c;
        if (orVar != null) {
            ((gz) orVar).g().postDelayed(new hy(qyVar, i16, h5Var, ayVar), j16);
        }
    }

    public final zx c() {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            return zx.f105471e;
        }
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.L).getValue()).p()).booleanValue();
        boolean z16 = false;
        boolean z17 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LBS_SAMECITY_SWITCH_CONFIG_INT_SYNC, 0) == 1;
        if (zBooleanValue && z17) {
            z16 = true;
        }
        if (z16) {
            return zx.f105470d;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f103019f, "getForbiddenStatus config forbidden", null);
        return zx.f105472f;
    }

    public final to2.c0 d() {
        return (to2.c0) ((oh5.n) this.f103020g).getValue();
    }

    public final com.tencent.mm.sdk.platformtools.q3 e() {
        return (com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.f103027n).getValue();
    }

    public final boolean f() {
        return this.f103017d == 35;
    }

    public final void h() {
        if (f()) {
            zx zxVarC = c();
            if (zxVarC.h()) {
                l(-4, zxVarC.i());
                return;
            }
            boolean zA3 = ((to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class))).A3();
            String str = this.f103019f;
            if (zA3) {
                yt4.n0 n0Var = (yt4.n0) bv4.n0.c(yt4.n0.class);
                yt4.h0 h0Var = yt4.h0.LOCAION;
                yt4.g0 g0Var = yt4.g0.f439603n;
                if (!((yt4.e1) n0Var).sa(h0Var, g0Var)) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "onClickPermission success", null);
                    ay ayVar = ay.f100440e;
                    yt4.n0 n0Var2 = (yt4.n0) bv4.n0.c(yt4.n0.class);
                    ((yt4.e1) n0Var2).fa(this.f103014a, h0Var, g0Var, new jy(this, ayVar));
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "onClickPermission fail", null);
            j();
        }
    }

    public final void i(ey eyVar) {
        zx zxVarC = c();
        if (zxVarC.h()) {
            eyVar.d(zxVarC);
            return;
        }
        boolean zA3 = ((to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class))).A3();
        boolean zSa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439603n);
        if (zA3 && zSa) {
            eyVar.b(true);
            return;
        }
        oh5.l lVarC3 = d().C3();
        to2.v vVarB3 = d().B3();
        if (((Number) lVarC3.f319907d).floatValue() == 0.0f) {
            if (((Number) lVarC3.f319908e).floatValue() == 0.0f) {
                if (vVarB3.f366386b == 0.0f) {
                    if (vVarB3.f366385a == 0.0f) {
                        if (zA3) {
                            eyVar.c(cy.f100657e);
                            return;
                        } else {
                            eyVar.c(cy.f100656d);
                            return;
                        }
                    }
                }
            }
        }
        if (zA3) {
            eyVar.a(cy.f100657e);
        } else {
            eyVar.a(cy.f100656d);
        }
        eyVar.b(false);
    }

    public final void j() {
        Boolean boolValueOf;
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LBS_SAMECITY_HAVE_DENIED_LOCATION_PERMISSION_BOOLEAN_SYNC, false);
        String str = this.f103019f;
        MMActivity mMActivity = this.f103014a;
        if (zO) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "requestLocationPermission with Lbs Manager", null);
            com.tencent.mm.plugin.finder.assist.n3.f96932a.c(mMActivity, false);
            return;
        }
        Object objL = rg0.j1.u().d().l(274436, null);
        if (cv0.c.f(objL instanceof String ? (String) objL : null)) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            boolValueOf = Boolean.valueOf(pp4.u.d(mMActivity, "android.permission.ACCESS_FINE_LOCATION", true));
            if (!boolValueOf.booleanValue()) {
                if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, false)) {
                    ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                    pp4.u.i(mMActivity, "android.permission.ACCESS_FINE_LOCATION", 79);
                } else {
                    dr.c0 c0Var = (dr.c0) bv4.n0.c(dr.c0.class);
                    String string = mMActivity.getString(R.string.f48233gh2, com.tencent.mm.sdk.platformtools.k2.d());
                    ((cr.a) c0Var).getClass();
                    c01.b.c(mMActivity, string, 30764, true);
                }
            }
        } else {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            pp4.u.l(mMActivity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 79);
            boolValueOf = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "requestLocationPermission checkLocation:" + boolValueOf, null);
    }

    public final void k(l75.a aVar, com.tencent.mm.plugin.finder.feed.model.f fVar, int i16, boolean z16, boolean z17, List list, CopyOnWriteArrayList copyOnWriteArrayList) {
        fk2.t0 t0Var = fk2.t0.f230628a;
        int iH0 = this.f103015b.H0();
        MMActivity context = this.f103014a;
        kotlin.jvm.internal.o.g(context, "context");
        boolean zA = t0Var.a();
        int i17 = this.f103017d;
        if (!zA) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onRefreshStart] tabType:" + i17 + " itemCount:" + i16 + " curPosition:" + iH0, null);
            fk2.t0.f230632e = i17;
            fk2.r0 r0VarC = t0Var.c(i17);
            r0VarC.f230577a = i16;
            r0VarC.f230579c = true;
            r0VarC.f230578b = iH0;
            t0Var.h(i17, 5, false);
            t0Var.g(context, i17, new oh5.l(5, 0), false);
        }
        if (this.f103018e.f101778e == 0) {
            ((to2.g1) d05.u.f207372a.e(dz0.w6.class).a(to2.g1.class)).f366231e.add(com.tencent.mm.plugin.finder.extension.reddot.l9.a(i17));
            fk2.v2 v2Var = fk2.v2.f230667a;
            fk2.s2 s2Var = (fk2.s2) ((HashMap) ((oh5.n) fk2.v2.f230668b).getValue()).get(Integer.valueOf(i17));
            if (s2Var != null) {
                s2Var.f230620a = false;
                s2Var.f230621b = null;
            }
        }
        if (!z16 && !z17 && ((Boolean) a20.f118939a.l0().p()).booleanValue()) {
            or orVar = this.f103016c;
            View f200111x = orVar != null ? ((gz) orVar).g().getF200111x() : null;
            if (f200111x != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                View view = f200111x;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenterHelper", "requestRefreshImpl", "(Lcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Lcom/tencent/mm/plugin/finder/feed/model/FeedRequestExtInfo;IZZLjava/util/List;Ljava/util/concurrent/CopyOnWriteArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenterHelper", "requestRefreshImpl", "(Lcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Lcom/tencent/mm/plugin/finder/feed/model/FeedRequestExtInfo;IZZLjava/util/List;Ljava/util/concurrent/CopyOnWriteArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = orVar != null ? ((gz) orVar).g() : null;
            if (refreshLoadMoreLayoutG != null) {
                refreshLoadMoreLayoutG.setShowLoadMoreLoading(false);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutG2 = orVar != null ? ((gz) orVar).g() : null;
            if (refreshLoadMoreLayoutG2 != null) {
                refreshLoadMoreLayoutG2.setLoadingMore(false);
            }
        }
        ah0.v.J(null, new py(this, copyOnWriteArrayList, list, aVar, fVar));
    }

    public final void l(int i16, sf2.h5 h5Var) {
        s65.q3 q3Var = new s65.q3(0);
        q3Var.f352589b = i16;
        q3Var.f352592e = h5Var;
        this.f103015b.y0(q3Var);
    }

    public final boolean m() {
        if (!this.f103024k) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f103019f, "tryRequestLocation but fragment invisible", null);
            return false;
        }
        to2.c0 c0VarD = d();
        kotlin.jvm.internal.o.f(c0VarD, "<get-locationVM>(...)");
        b32.i1.Y2(c0VarD, false, null, 2, null);
        return true;
    }
}
