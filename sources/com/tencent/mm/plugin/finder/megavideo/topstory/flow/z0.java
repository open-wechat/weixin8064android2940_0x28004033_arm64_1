package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import l52.p1;
import sf2.j5;
import wq4.al2;
import wq4.lk2;
import xm2.j7;
import ye2.f1;

/* loaded from: classes2.dex */
public final class z0 implements j {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f114112a;

    /* renamed from: b, reason: collision with root package name */
    public final String f114113b;

    /* renamed from: c, reason: collision with root package name */
    public final String f114114c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f114115d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f114116e;

    /* renamed from: f, reason: collision with root package name */
    public long f114117f;

    /* renamed from: g, reason: collision with root package name */
    public i f114118g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f114119h;

    /* renamed from: i, reason: collision with root package name */
    public int f114120i;

    public z0(Activity activity, String finderContextId) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(finderContextId, "finderContextId");
        this.f114112a = activity;
        this.f114113b = finderContextId;
        this.f114114c = "Finder.MegaVideo.MegaVideoNativeStrategy";
        this.f114115d = oh5.h.a(new x0(this));
        oh5.g gVarA = oh5.h.a(new y0(this));
        this.f114116e = gVarA;
        this.f114118g = i.f114004e;
        ye2.p0 p0VarF = f();
        f1 callback = (f1) ((oh5.n) gVarA).getValue();
        p0VarF.getClass();
        kotlin.jvm.internal.o.g(callback, "callback");
        we2.u0 u0Var = we2.u0.f391426a;
        u0Var.m(p0VarF.f435182c, "onAttach callback=" + callback.hashCode());
        d05.u uVar = d05.u.f207372a;
        Activity activity2 = p0VarF.f435180a;
        jz jzVar = (jz) uVar.b(activity2).a(jz.class);
        String strE = np2.c.e(activity2);
        jzVar.getClass();
        kotlin.jvm.internal.o.g(strE, "<set-?>");
        jzVar.D = strE;
        p0VarF.f435184e = callback;
        RecyclerView recyclerView = callback.getRecyclerView();
        recyclerView.f(new ye2.u(p0VarF));
        recyclerView.setLayoutManager(new LinearLayoutManagerWrapper(activity2));
        k kVar = new k(p0VarF.j().getDataListJustForAdapter(), false, p0VarF);
        kVar.f20416o = new ye2.v(p0VarF, recyclerView);
        recyclerView.setAdapter(kVar);
        androidx.lifecycle.c1 c1VarA = uVar.b(activity2).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            nVarM3.d(recyclerView);
        }
        s65.a1.g(recyclerView, new ye2.w(p0VarF, recyclerView));
        boolean z16 = u0Var.g() && !u0Var.h();
        j7 j7Var = p0VarF.f435187h;
        j7Var.f425007x = z16;
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity2;
        j7.t0(j7Var, appCompatActivity, null, new ye2.y(p0VarF), false, 8, null);
        Dispatcher.register$default(p0VarF.j(), callback.a(), false, 2, null);
        p0VarF.j().f113962g = new ye2.w0(callback);
        p0VarF.j().f113963h = new ye2.a0(p0VarF);
        h42.c cVarL3 = ((jz) uVar.c(appCompatActivity).a(jz.class)).L3(9);
        if (cVarL3 != null) {
            cVarL3.a(new ye2.b0(p0VarF));
        }
        p0VarF.f435193n.alive();
        p0VarF.f435196q.alive();
        p0VarF.f435194o.alive();
        p0VarF.f435205z.alive();
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void a(int i16, int i17, String reportFeedId, lk2 lk2Var) {
        ra raVar;
        String str;
        int i18;
        String str2;
        kotlin.jvm.internal.o.g(reportFeedId, "reportFeedId");
        this.f114119h = true;
        this.f114118g = i.f114004e;
        this.f114120i = i16;
        ((f1) ((oh5.n) this.f114116e).getValue()).g(true);
        ye2.p0 p0VarF = f();
        ArrayList dataListJustForAdapter = p0VarF.j().getDataListJustForAdapter();
        ArrayList arrayList = new ArrayList();
        Iterator it = dataListJustForAdapter.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof af2.a) {
                arrayList.add(next);
            }
        }
        boolean z16 = !arrayList.isEmpty();
        String str3 = p0VarF.f435182c;
        if (z16) {
            m2.j(str3, "requestInit but data cache exist!", null);
        } else {
            if (lk2Var != null) {
                raVar = new ra();
                raVar.y0(lk2Var);
            } else {
                raVar = null;
            }
            if (!(((raVar != null ? raVar.field_tipsId : null) == null || raVar.field_tips_uuid == null || raVar.N.getLong(3) == 0) ? false : true)) {
                raVar = null;
            }
            we2.u0.f391426a.m(str3, "source1 requestInit, reddot=" + raVar);
            to2.w0 w0Var = (to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class);
            al2 reportContextObj = p0VarF.l();
            w0Var.getClass();
            kotlin.jvm.internal.o.g(reportContextObj, "reportContextObj");
            p0VarF.j().f(raVar);
            BaseFeedLoader.requestInit$default(p0VarF.j(), false, 1, null);
        }
        ye2.p0 p0VarF2 = f();
        p0VarF2.getClass();
        p0VarF2.f435190k = true;
        int i19 = i17 == 0 ? 2 : 1;
        bf2.a aVarK = p0VarF2.k();
        long jLongValue = ((Number) ((oh5.n) p0VarF2.f435183d).getValue()).longValue();
        qq1.c cVar = qq1.c.MainUI;
        long j16 = 50030;
        int i26 = p0VarF2.j().f113970r;
        aVarK.getClass();
        String sessionKey = p0VarF2.f435181b;
        kotlin.jvm.internal.o.g(sessionKey, "sessionKey");
        if (aVarK.f15047d) {
            i18 = 1;
            str = sessionKey;
        } else {
            aVarK.f15047d = true;
            aVarK.f15052i = i19;
            aVarK.f15045b = i26;
            aVarK.f15053j = System.currentTimeMillis();
            StringBuilder sb6 = new StringBuilder("MegaVideo-Trace onEnterPage, enterType:");
            sb6.append(i19);
            sb6.append(" hitCache:");
            sb6.append(aVarK.f15045b);
            sb6.append(", sessionId:");
            str = sessionKey;
            long j17 = aVarK.f15044a;
            sb6.append(j17);
            m2.j("MicroMsg.MegaVideoPerformanceMonitor", sb6.toString(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.E(31240, 1, Integer.valueOf(aVarK.f15045b), 0, 0, Long.valueOf(j17), Integer.valueOf(i19));
            i18 = 1;
        }
        aVarK.b(str, jLongValue, j16, 1, i19, i18 == i26);
        p0VarF2.k().e();
        j7 j7Var = p0VarF2.f435187h;
        j7Var.getClass();
        Activity context = p0VarF2.f435180a;
        kotlin.jvm.internal.o.g(context, "context");
        j7Var.L();
        ((FinderVideoRecycler) j7Var.f424994h).S3(context);
        p0VarF2.g();
        if (p0VarF2.f435190k) {
            kotlinx.coroutines.l.d(p0VarF2.f435192m, null, null, new ye2.o0(null), 3, null);
        }
        p0VarF2.p();
        m2.j(this.f114114c, "MegaVideoReportTrace page_in select", null);
        this.f114117f = System.currentTimeMillis();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[9];
        lVarArr[0] = new oh5.l("page_name", "TopStoryFinderLongVideoListPage");
        lVarArr[1] = new oh5.l("page_id", 50030);
        lVarArr[2] = new oh5.l("finder_context_id", this.f114113b);
        lVarArr[3] = new oh5.l("comment_scene", 281);
        lVarArr[4] = new oh5.l("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(this.f114112a));
        lVarArr[5] = new oh5.l("page_enter_type", Integer.valueOf(i16));
        if (lk2Var == null || (str2 = lk2Var.f404138h) == null) {
            str2 = "";
        }
        lVarArr[6] = new oh5.l("tipsid", str2);
        lVarArr[7] = new oh5.l("from_tab_type", Integer.valueOf(i17));
        lVarArr[8] = new oh5.l("source_feedid", reportFeedId);
        ((kq1.a) vVar).Qb("page_in", null, ph5.c1.j(lVarArr), 1, false);
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void b(i targetPage) {
        kotlin.jvm.internal.o.g(targetPage, "targetPage");
        this.f114118g = targetPage;
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void c(com.tencent.mm.plugin.finder.extension.reddot.a baseRedDotResult) {
        kotlin.jvm.internal.o.g(baseRedDotResult, "baseRedDotResult");
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void d() {
        this.f114119h = false;
        ((f1) ((oh5.n) this.f114116e).getValue()).g(false);
        ye2.p0 p0VarF = f();
        p0VarF.f435190k = false;
        p0VarF.E.clear();
        p0VarF.D.clear();
        p0VarF.k().d();
        j7 j7Var = p0VarF.f435187h;
        j7Var.getClass();
        Activity context = p0VarF.f435180a;
        kotlin.jvm.internal.o.g(context, "context");
        ((FinderVideoRecycler) j7Var.f424994h).P3(context);
        p0VarF.d();
        if (!p0VarF.i()) {
            m2.j(p0VarF.f435182c, "mega_verify stop", null);
            q2 q2Var = p0VarF.f435197r;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            p0VarF.f435197r = null;
        }
        m2.j(this.f114114c, "MegaVideoReportTrace page_out unselect", null);
        long jCurrentTimeMillis = this.f114117f > 0 ? System.currentTimeMillis() - this.f114117f : -1L;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l lVar = new oh5.l("page_name", "TopStoryFinderLongVideoListPage");
        qq1.c cVar = qq1.c.MainUI;
        ((kq1.a) vVar).Qb("page_out", null, ph5.c1.j(lVar, new oh5.l("page_id", 50030), new oh5.l("finder_context_id", this.f114113b), new oh5.l("comment_scene", 281), new oh5.l("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(this.f114112a)), new oh5.l("page_out_type", 1), new oh5.l("stay_time", Long.valueOf(jCurrentTimeMillis))), 1, false);
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public boolean e(boolean z16) {
        Object next;
        ym2.b0 b0Var;
        zh1.x xVarDa;
        ye2.p0 p0VarF = f();
        p0VarF.getClass();
        long jI2 = p1.L.a().I2();
        StringBuilder sb6 = new StringBuilder("onResume fromCreate=");
        sb6.append(z16);
        sb6.append(" autoPlayMode=");
        we2.u0 u0Var = we2.u0.f391426a;
        sb6.append(we2.u0.f391428c);
        sb6.append(", floatballFeedId=");
        sb6.append(ah0.v.t(jI2));
        String string = sb6.toString();
        String str = p0VarF.f435182c;
        m2.j(str, string, null);
        if (u0Var.g()) {
            j7 j7Var = p0VarF.f435187h;
            if (jI2 != 0) {
                zh1.d0 d0Var = p0VarF.A;
                if (d0Var == null) {
                    d0Var = new ye2.d0(p0VarF);
                }
                p0VarF.A = d0Var;
                zh1.x xVarDa2 = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
                if (xVarDa2 != null) {
                    xVarDa2.a0(32, p0VarF.A);
                }
                j7Var.f425006w = false;
            } else {
                j7Var.f425006w = true;
                zh1.d0 d0Var2 = p0VarF.A;
                if (d0Var2 != null && (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) != null) {
                    xVarDa.n0(32, d0Var2);
                }
                ye2.b bVar = p0VarF.f435184e;
                if (bVar != null) {
                    View viewH = ((f1) bVar).h();
                    kotlin.jvm.internal.o.f(viewH, "<get-root>(...)");
                    viewH.post(ye2.e0.f435126d);
                }
                if (!z16 && (b0Var = j7Var.f424997n) != null) {
                    b0Var.f0(str + "_resume");
                }
            }
        }
        if (!z16) {
            Iterator it = p0VarF.j().getDataListJustForAdapter().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((j5) next) instanceof af2.c) {
                    break;
                }
            }
            j5 j5Var = (j5) next;
            Long lValueOf = j5Var != null ? Long.valueOf(j5Var.getItemId()) : null;
            ye2.b bVar2 = p0VarF.f435184e;
            c2 adapter = bVar2 != null ? ((f1) bVar2).getRecyclerView().getAdapter() : null;
            k kVar = adapter instanceof k ? (k) adapter : null;
            c75.s0 s0Var = kVar != null ? (c75.s0) c75.n0.V(kVar, lValueOf != null ? lValueOf.longValue() : -1L, false, 2, null) : null;
            j5 j5Var2 = s0Var != null ? (j5) s0Var.f20435i : null;
            BaseFinderFeed baseFinderFeed = j5Var2 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var2 : null;
            if (s0Var != null && baseFinderFeed != null) {
                ze2.r.f444454f.a(s0Var, baseFinderFeed, false);
            }
            LinkedList linkedList = new LinkedList();
            to2.w0 w0Var = (to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class);
            List listA3 = w0Var.A3();
            kotlin.jvm.internal.o.f(listA3, "<get-seeLaterFeedList>(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(listA3, 10));
            Iterator it5 = listA3.iterator();
            while (it5.hasNext()) {
                arrayList.add((BaseFinderFeed) it5.next());
            }
            w0Var.A3().clear();
            m2.j("Finder.LongVideoVM", "removeSeeLaterList size=" + arrayList.size() + ",map size=" + w0Var.A3().size(), null);
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                j5 j5Var3 = (j5) it6.next();
                if (j5Var3 instanceof cf2.c) {
                    linkedList.add(j5Var3);
                } else if (j5Var3 instanceof BaseFinderFeed) {
                    linkedList.add((cf2.c) dl2.t.f214868a.o(((BaseFinderFeed) j5Var3).getFeedObject(), 11003));
                }
            }
            if (!linkedList.isEmpty()) {
                List listT0 = ph5.n0.T0(p0VarF.j().c().c());
                ArrayList arrayList2 = (ArrayList) listT0;
                if (arrayList2.isEmpty()) {
                    p0VarF.j().i(linkedList, linkedList);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : linkedList) {
                        cf2.c cVar = (cf2.c) obj;
                        Iterator it7 = arrayList2.iterator();
                        int i16 = 0;
                        while (true) {
                            if (!it7.hasNext()) {
                                i16 = -1;
                                break;
                            }
                            if (((cf2.c) it7.next()).getItemId() == cVar.getItemId()) {
                                break;
                            }
                            i16++;
                        }
                        if (i16 == -1) {
                            arrayList3.add(obj);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList2.addAll(0, arrayList3);
                        p0VarF.j().i(listT0, arrayList3);
                    }
                }
            }
        }
        p0VarF.k().e();
        if (p0VarF.f435190k) {
            kotlinx.coroutines.l.d(p0VarF.f435192m, null, null, new ye2.o0(null), 3, null);
        }
        if (!z16 && this.f114119h) {
            m2.j(this.f114114c, "MegaVideoReportTrace page_in onResume", null);
            this.f114117f = System.currentTimeMillis();
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[7];
            lVarArr[0] = new oh5.l("page_name", "TopStoryFinderLongVideoListPage");
            qq1.c cVar2 = qq1.c.MainUI;
            lVarArr[1] = new oh5.l("page_id", 50030);
            lVarArr[2] = new oh5.l("finder_context_id", this.f114113b);
            lVarArr[3] = new oh5.l("comment_scene", 281);
            lVarArr[4] = new oh5.l("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(this.f114112a));
            lVarArr[5] = new oh5.l("page_enter_type", Integer.valueOf(this.f114120i));
            i iVar = this.f114118g;
            lVarArr[6] = new oh5.l("page_in_type", Integer.valueOf(iVar == i.f114004e ? 1 : iVar.f114009d));
            ((kq1.a) vVar).Qb("page_in", null, ph5.c1.j(lVarArr), 1, false);
            ye2.p0 p0VarF2 = f();
            p0VarF2.g();
            p0VarF2.p();
        }
        i iVar2 = this.f114118g;
        iVar2.getClass();
        boolean z17 = !(iVar2 == i.f114005f || iVar2 == i.f114006g || iVar2 == i.f114007h);
        this.f114118g = i.f114004e;
        return z17;
    }

    public final ye2.p0 f() {
        return (ye2.p0) this.f114115d.getValue();
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onDestroy() {
        ye2.p0 p0VarF = f();
        p0VarF.getClass();
        we2.u0 u0Var = we2.u0.f391426a;
        StringBuilder sb6 = new StringBuilder("onDetach callback=");
        ye2.b bVar = p0VarF.f435184e;
        sb6.append(bVar != null ? bVar.hashCode() : 0);
        u0Var.m(p0VarF.f435182c, sb6.toString());
        p0VarF.k().d();
        p0VarF.f435193n.dead();
        p0VarF.f435196q.dead();
        p0VarF.f435194o.dead();
        p0VarF.f435205z.dead();
        p0VarF.d();
        ((to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class)).getClass();
        ye2.b bVar2 = p0VarF.f435184e;
        if (bVar2 != null) {
            p0VarF.j().unregister(((f1) bVar2).a());
        }
        p0VarF.f435184e = null;
        p0VarF.A = null;
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public boolean onPause() {
        ((f1) ((oh5.n) this.f114116e).getValue()).g(false);
        if (this.f114119h) {
            m2.j(this.f114114c, "MegaVideoReportTrace page_out onPause", null);
            long jCurrentTimeMillis = this.f114117f > 0 ? System.currentTimeMillis() - this.f114117f : -1L;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l lVar = new oh5.l("page_name", "TopStoryFinderLongVideoListPage");
            qq1.c cVar = qq1.c.MainUI;
            ((kq1.a) vVar).Qb("page_out", null, ph5.c1.j(lVar, new oh5.l("page_id", 50030), new oh5.l("finder_context_id", this.f114113b), new oh5.l("comment_scene", 281), new oh5.l("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(this.f114112a)), new oh5.l("page_out_type", 2), new oh5.l("stay_time", Long.valueOf(jCurrentTimeMillis))), 1, false);
            ye2.p0 p0VarF = f();
            p0VarF.E.clear();
            p0VarF.D.clear();
            bf2.a aVarK = p0VarF.k();
            synchronized (aVarK) {
                if (aVarK.f15055l != null && !aVarK.f15057n) {
                    aVarK.f15057n = true;
                    aVarK.a(3);
                }
            }
            if (!p0VarF.i()) {
                m2.j(p0VarF.f435182c, "mega_verify stop", null);
                q2 q2Var = p0VarF.f435197r;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                p0VarF.f435197r = null;
            }
        }
        i iVar = this.f114118g;
        iVar.getClass();
        return !(iVar == i.f114005f || iVar == i.f114006g || iVar == i.f114007h);
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onStart() {
    }

    @Override // com.tencent.mm.plugin.finder.megavideo.topstory.flow.j
    public void onStop() {
        zh1.x xVarDa;
        ye2.p0 p0VarF = f();
        p0VarF.f435187h.f425006w = true;
        zh1.d0 d0Var = p0VarF.A;
        if (d0Var == null || (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) == null) {
            return;
        }
        xVarDa.n0(32, d0Var);
    }
}
