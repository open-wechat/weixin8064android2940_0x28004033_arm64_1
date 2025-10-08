package p62;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.plugin.finder.live.component.LuckyMoneyResultReceiev;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import qb2.dd;
import qb2.nc;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class z3 implements t3 {

    /* renamed from: n, reason: collision with root package name */
    public static final v3 f325255n = new v3(null);

    /* renamed from: d, reason: collision with root package name */
    public final tb2.e f325256d;

    /* renamed from: e, reason: collision with root package name */
    public final aj0.c f325257e;

    /* renamed from: f, reason: collision with root package name */
    public final xd2.p f325258f;

    /* renamed from: g, reason: collision with root package name */
    public final String f325259g;

    /* renamed from: h, reason: collision with root package name */
    public u3 f325260h;

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentLinkedDeque f325261i;

    /* renamed from: m, reason: collision with root package name */
    public LuckyMoneyResultReceiev f325262m;

    public z3(tb2.e liveData, aj0.c statusMonitor, xd2.p pVar) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f325256d = liveData;
        this.f325257e = statusMonitor;
        this.f325258f = pVar;
        this.f325259g = "FinderLiveLuckyMoneyBubblePresenter_" + hashCode();
        this.f325261i = new ConcurrentLinkedDeque();
    }

    public final Map c() {
        String strS;
        oh5.l[] lVarArr = new oh5.l[11];
        tb2.e eVar = this.f325256d;
        jp1 jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q;
        if (jp1Var != null) {
            long j16 = jp1Var.getLong(0);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            strS = fx1.b.s(j16);
        } else {
            strS = null;
        }
        lVarArr[0] = new oh5.l("live_id", strS);
        jp1 jp1Var2 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q;
        lVarArr[1] = new oh5.l("live_start_time", jp1Var2 != null ? Integer.valueOf(jp1Var2.getInteger(4)) : null);
        long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[2] = new oh5.l("feed_id", fx1.b.s(j17));
        lVarArr[3] = new oh5.l("live_time", ((zd2.x0) eVar.a(zd2.x0.class)).f444317q != null ? Long.valueOf(System.currentTimeMillis() - (r3.getInteger(4) * 1000)) : null);
        lVarArr[4] = new oh5.l("session_buffer", ((zd2.x0) eVar.a(zd2.x0.class)).f444322v);
        lVarArr[5] = new oh5.l("enter_session_id", Long.valueOf(((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[6] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[7] = new oh5.l("finder_tab_context_id", fx1.b.d());
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        lVarArr[8] = new oh5.l("comment_scene", ex1.a.f224471n);
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        lVarArr[9] = new oh5.l("finder_username", v0Var != null ? v0Var.f444185n : null);
        lVarArr[10] = new oh5.l("behaviour_session_id", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
        return ph5.c1.k(lVarArr);
    }

    public String e() {
        w3 w3Var;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f325261i;
        if (concurrentLinkedDeque.isEmpty() || (w3Var = (w3) concurrentLinkedDeque.peekFirst()) == null) {
            return null;
        }
        return w3Var.f325191c;
    }

    public void f() {
        StringBuilder sb6 = new StringBuilder("onBubbleClick: current size:");
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f325261i;
        sb6.append(concurrentLinkedDeque.size());
        com.tencent.mm.sdk.platformtools.m2.j(this.f325259g, sb6.toString(), null);
        w3 w3Var = (w3) concurrentLinkedDeque.peekFirst();
        Object obj = this.f325260h;
        g62.a aVar = obj instanceof g62.a ? (g62.a) obj : null;
        int i16 = aVar != null && aVar.t() ? 2 : 1;
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y00.w0.Yd((y00.w0) mVarC, yc2.l4.f434085e, TextUtils.isEmpty(w3Var != null ? w3Var.f325191c : null) ? yc2.k4.f434068f : yc2.k4.f434069g, false, i16, 4, null);
        u3 u3Var = this.f325260h;
        MMFragmentActivity activity = u3Var != null ? u3Var.getActivity() : null;
        if (w3Var == null || activity == null) {
            return;
        }
        if (this.f325262m == null) {
            Handler handlerCreateFreeHandler = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
            kotlin.jvm.internal.o.f(handlerCreateFreeHandler, "createFreeHandler(...)");
            this.f325262m = new LuckyMoneyResultReceiev(this, handlerCreateFreeHandler);
        }
        LuckyMoneyResultReceiev luckyMoneyResultReceiev = this.f325262m;
        if (luckyMoneyResultReceiev != null) {
            luckyMoneyResultReceiev.f105702f = new WeakReference(w3Var);
            com.tencent.mm.sdk.platformtools.m2.j(luckyMoneyResultReceiev.f105700d, "setLuckyMoneyShowInfo info:" + w3Var, null);
        }
        aj0.c cVar = this.f325257e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        dd finderLiveAssistant = k0Var != null ? k0Var.getFinderLiveAssistant() : null;
        if (finderLiveAssistant != null) {
            ((qb2.e4) finderLiveAssistant).S(activity, w3Var.f325189a, this.f325262m, new x3(this));
        }
    }

    public final void i(w3 showInfo) {
        Set set;
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        dd2.i iVar = (dd2.i) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).f63102t).getValue();
        long j16 = ((zd2.x0) this.f325256d.a(zd2.x0.class)).f444317q.getLong(0);
        iVar.getClass();
        StringBuilder sb6 = new StringBuilder("updateCache liveId:");
        sb6.append(j16);
        sb6.append(" sendId:");
        String str = showInfo.f325190b;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLuckyMoneyStorage", sb6.toString(), null);
        if (str != null && (set = (Set) iVar.f210254f.get(Long.valueOf(j16))) != null) {
            set.add(str);
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f325261i;
        concurrentLinkedDeque.remove(showInfo);
        u3 u3Var = this.f325260h;
        if (u3Var != null) {
            u3Var.k(concurrentLinkedDeque.size());
        }
    }

    @Override // gj2.a
    public void onDetach() {
        StringBuilder sb6 = new StringBuilder("onDetach ");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j(this.f325259g, sb6.toString(), null);
        u3 u3Var = this.f325260h;
        if (u3Var != null) {
            u3Var.destroy();
        }
        this.f325260h = null;
    }
}
