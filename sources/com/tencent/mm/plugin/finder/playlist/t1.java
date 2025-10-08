package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.u00;
import com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedSupportSlideUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.ui.zk;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;
import s65.q3;
import sf2.q6;
import wq4.al2;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class t1 implements BaseFinderFeedLoader.IFetchDoneListener {

    /* renamed from: a */
    public final Context f115524a;

    /* renamed from: b */
    public final f2 f115525b;

    /* renamed from: c */
    public e2 f115526c;

    /* renamed from: d */
    public FinderPlayListDrawer f115527d;

    /* renamed from: e */
    public m0 f115528e;

    /* renamed from: f */
    public WxRecyclerAdapter f115529f;

    /* renamed from: g */
    public final kotlinx.coroutines.x0 f115530g;

    /* renamed from: h */
    public final oh5.g f115531h;

    /* renamed from: i */
    public final boolean f115532i;

    /* renamed from: j */
    public final oh5.g f115533j;

    /* renamed from: k */
    public final oh5.g f115534k;

    /* renamed from: l */
    public final oh5.g f115535l;

    /* renamed from: m */
    public final oh5.g f115536m;

    /* renamed from: n */
    public final oh5.g f115537n;

    /* renamed from: o */
    public final oh5.g f115538o;

    /* renamed from: p */
    public long f115539p;

    /* renamed from: q */
    public volatile com.tencent.mm.protobuf.g f115540q;

    /* renamed from: r */
    public volatile boolean f115541r;

    /* renamed from: s */
    public boolean f115542s;

    /* renamed from: t */
    public boolean f115543t;

    /* renamed from: u */
    public boolean f115544u;

    /* renamed from: v */
    public int f115545v;

    /* renamed from: w */
    public final boolean f115546w;

    /* renamed from: x */
    public final q0 f115547x;

    public t1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f115524a = context;
        this.f115525b = new f2();
        this.f115530g = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f115531h = oh5.h.a(new x0(this));
        this.f115532i = i().getBooleanExtra("KEY_FINDER_SELF_FLAG", false);
        this.f115533j = oh5.h.a(new p1(this));
        this.f115534k = oh5.h.a(new r1(this));
        this.f115535l = oh5.h.a(new t0(this));
        this.f115536m = oh5.h.a(new s1(this));
        this.f115537n = oh5.h.a(new q1(this));
        this.f115538o = oh5.h.a(new s0(this));
        this.f115541r = true;
        this.f115543t = true;
        this.f115544u = true;
        this.f115545v = -1;
        this.f115546w = true;
        this.f115547x = new q0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.finder.playlist.t1 r8, sf2.q6 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof com.tencent.mm.plugin.finder.playlist.r0
            if (r0 == 0) goto L16
            r0 = r10
            com.tencent.mm.plugin.finder.playlist.r0 r0 = (com.tencent.mm.plugin.finder.playlist.r0) r0
            int r1 = r0.f115510f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f115510f = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.playlist.r0 r0 = new com.tencent.mm.plugin.finder.playlist.r0
            r0.<init>(r8, r10)
        L1b:
            r5 = r0
            java.lang.Object r10 = r5.f115508d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f115510f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L77
            goto L70
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L77
            g32.l1 r1 = new g32.l1     // Catch: java.lang.Throwable -> L77
            android.content.Context r8 = r8.f115524a     // Catch: java.lang.Throwable -> L77
            java.lang.String r10 = "context"
            kotlin.jvm.internal.o.g(r8, r10)     // Catch: java.lang.Throwable -> L77
            boolean r10 = r8 instanceof com.tencent.mm.ui.MMFragmentActivity     // Catch: java.lang.Throwable -> L77
            r3 = 0
            if (r10 == 0) goto L57
            androidx.appcompat.app.AppCompatActivity r8 = (androidx.appcompat.app.AppCompatActivity) r8     // Catch: java.lang.Throwable -> L77
            d05.z r10 = d05.z.f207384a     // Catch: java.lang.Throwable -> L77
            d05.v r8 = r10.a(r8)     // Catch: java.lang.Throwable -> L77
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r10 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r8 = r8.a(r10)     // Catch: java.lang.Throwable -> L77
            com.tencent.mm.plugin.finder.viewmodel.component.jz r8 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r8     // Catch: java.lang.Throwable -> L77
            goto L58
        L57:
            r8 = r3
        L58:
            if (r8 == 0) goto L5e
            wq4.al2 r3 = r8.J3()     // Catch: java.lang.Throwable -> L77
        L5e:
            r1.<init>(r9, r3)     // Catch: java.lang.Throwable -> L77
            r8 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f115510f = r2     // Catch: java.lang.Throwable -> L77
            r2 = r8
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L77
            if (r10 != r0) goto L70
            goto L83
        L70:
            wq4.d51 r10 = (wq4.d51) r10     // Catch: java.lang.Throwable -> L77
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L77
            goto L82
        L77:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
        L82:
            r0 = r8
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.t1.a(com.tencent.mm.plugin.finder.playlist.t1, sf2.q6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void b(t1 t1Var, boolean z16) {
        Context context = t1Var.f115524a;
        boolean z17 = context instanceof FinderTopicTimelineUI;
        if (z17) {
            FinderTopicTimelineUI finderTopicTimelineUI = z17 ? (FinderTopicTimelineUI) context : null;
            if (finderTopicTimelineUI != null) {
                if (!z16) {
                    u00 u00Var = finderTopicTimelineUI.A;
                    if (u00Var != null) {
                        u00Var.o0();
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("presenter");
                        throw null;
                    }
                }
                u00 u00Var2 = finderTopicTimelineUI.A;
                if (u00Var2 == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                BaseFeedLoader baseFeedLoader = u00Var2.f101244s;
                if (baseFeedLoader != null) {
                    BaseFeedLoader.requestLoadMore$default(baseFeedLoader, false, 1, null);
                }
                u00Var2.C = true;
                return;
            }
            return;
        }
        if (!t1Var.j()) {
            ma5.g gVarJ = new g32.n0(t1Var.h().f115389a, t1Var.h().f115390b, ((Number) ((oh5.n) t1Var.f115534k).getValue()).intValue(), t1Var.f115540q, null, ((Number) ((oh5.n) t1Var.f115533j).getValue()).intValue(), (String) ((oh5.n) t1Var.f115535l).getValue(), (String) ((oh5.n) t1Var.f115536m).getValue(), (String) ((oh5.n) t1Var.f115537n).getValue(), null, (al2) ((oh5.n) t1Var.f115538o).getValue(), 0.0f, 0.0f, 0, 0, Integer.valueOf(z16 ? 2 : 19), null, null, t1Var.h().f115392d, 0, null, null, null, null, null, null, null, 133921280, null).j();
            Context context2 = t1Var.f115524a;
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context2);
            gVarJ.s(new o1(t1Var, z16));
            return;
        }
        Context context3 = t1Var.f115524a;
        FinderShareFeedRelUI finderShareFeedRelUI = context3 instanceof FinderShareFeedRelUI ? (FinderShareFeedRelUI) context3 : null;
        if (finderShareFeedRelUI != null) {
            if (z16) {
                zk zkVar = finderShareFeedRelUI.A;
                if (zkVar != null) {
                    zkVar.L();
                    return;
                } else {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
            }
            zk zkVar2 = finderShareFeedRelUI.A;
            if (zkVar2 != null) {
                zkVar2.t0(false);
            } else {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
        }
    }

    public final void c() {
        if (!this.f115543t) {
            m0 m0Var = this.f115528e;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            RefreshLoadMoreLayout.I(m0Var.t(), null, 1, null);
            m0 m0Var2 = this.f115528e;
            if (m0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            View f200111x = m0Var2.t().getF200111x();
            View viewFindViewById = f200111x != null ? f200111x.findViewById(R.id.ilh) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerPresenter", "checkLoadMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerPresenter", "checkLoadMore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.f115542s) {
            m0 m0Var3 = this.f115528e;
            if (m0Var3 != null) {
                m0Var3.h(true);
                return;
            } else {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
        }
        m0 m0Var4 = this.f115528e;
        if (m0Var4 != null) {
            m0Var4.h(false);
        } else {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
    }

    public final q6 d(com.tencent.mm.protobuf.g gVar, int i16, Long l16) {
        q6 q6Var = new q6(null, 0, 0L, 0L, 0, null, 63, null);
        q6Var.f355543a = gVar;
        q6Var.f355544b = 16;
        q6Var.f355545c = l16 != null ? l16.longValue() : h().f115389a;
        ss0 ss0Var = h().f115392d;
        if (ss0Var != null) {
            q6Var.f355546d = ss0Var.getLong(0);
            if (ss0Var.getInteger(21) != 0) {
                q6Var.f355544b = ss0Var.getInteger(21);
            }
            q6Var.f355548f = ss0Var.getByteString(22);
        }
        q6Var.f355547e = i16;
        return q6Var;
    }

    public final boolean e() {
        return h().f115393e == null && h().f115392d != null && ((Number) a20.f118939a.O().p()).intValue() == 1;
    }

    public final boolean f() {
        if (h().f115393e != null) {
            return true;
        }
        ss0 ss0Var = h().f115392d;
        long j16 = ss0Var != null ? ss0Var.getLong(0) : 0L;
        ss0 ss0Var2 = h().f115392d;
        return (j16 == 0 || (ss0Var2 != null ? ss0Var2.getInteger(21) : 0) == 0) ? false : true;
    }

    public final void g(boolean z16, int i16) {
        q3 q3Var = new q3(0);
        q3Var.f352593f = z16 ? this.f115543t : this.f115542s;
        q3Var.f352595h = i16;
        if (i16 > 0) {
            q3Var.f352594g = false;
        }
        if (z16) {
            m0 m0Var = this.f115528e;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            m0Var.t().onPreFinishLoadMoreSmooth(q3Var);
        } else {
            m0 m0Var2 = this.f115528e;
            if (m0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            m0Var2.t().Q(q3Var);
        }
        m0 m0Var3 = this.f115528e;
        if (m0Var3 != null) {
            ah0.v.T(500L, new l0(m0Var3));
        } else {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
    }

    public final e2 h() {
        e2 e2Var = this.f115526c;
        if (e2Var != null) {
            return e2Var;
        }
        kotlin.jvm.internal.o.o("initParam");
        throw null;
    }

    public final Intent i() {
        return (Intent) this.f115531h.getValue();
    }

    public final boolean j() {
        ss0 ss0Var = h().f115392d;
        return ss0Var != null && ss0Var.getInteger(10) == 1;
    }

    public final boolean k() {
        ss0 ss0Var = h().f115392d;
        return (ss0Var != null ? ss0Var.getInteger(10) : 0) != 0;
    }

    public final void l() {
        Map map;
        if (this.f115541r) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerPresenter", "onDetach: can not detach, because it is not attached", null);
            return;
        }
        if (j() || (this.f115524a instanceof FinderTopicTimelineUI)) {
            Context context = this.f115524a;
            FinderLoaderFeedSupportSlideUI finderLoaderFeedSupportSlideUI = context instanceof FinderLoaderFeedSupportSlideUI ? (FinderLoaderFeedSupportSlideUI) context : null;
            if (finderLoaderFeedSupportSlideUI != null) {
                BaseFeedLoader baseFeedLoader = finderLoaderFeedSupportSlideUI.e7().f101244s;
                FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = baseFeedLoader instanceof FinderFeedShareRelativeListLoader ? (FinderFeedShareRelativeListLoader) baseFeedLoader : null;
                if (finderFeedShareRelativeListLoader != null) {
                    finderFeedShareRelativeListLoader.unregisterFetchDoneListener(this);
                }
            }
        }
        m("page_out");
        f2 f2Var = this.f115525b;
        com.tencent.mm.protobuf.g gVar = this.f115540q;
        boolean z16 = this.f115542s;
        boolean z17 = this.f115543t;
        ss0 ss0Var = f2Var.f115401c;
        long j16 = ss0Var != null ? ss0Var.getLong(0) : 0L;
        ss0 ss0Var2 = f2Var.f115401c;
        int integer = ss0Var2 != null ? ss0Var2.getInteger(10) : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListLoader", "onDetach id: " + j16 + ", size:" + f2Var.f115399a.size(), null);
        if (f2Var.f115399a.size() > 0 && j16 != 0) {
            c cVar = c.f115366a;
            ArrayList arrayList = f2Var.f115399a;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof a2) {
                    arrayList2.add(next);
                }
            }
            List listQ0 = ph5.n0.Q0(arrayList2);
            synchronized (cVar) {
                synchronized (c.f115366a) {
                    map = c.f115367b;
                    map.remove(new a(j16, integer));
                }
            }
        }
        if (j16 != 0) {
            synchronized (c.f115366a) {
            }
        }
        f2Var.f115399a.clear();
        WxRecyclerAdapter wxRecyclerAdapter = this.f115529f;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
        this.f115540q = null;
        this.f115541r = true;
        q(false);
        p(true);
    }

    public final void m(String str) {
        FinderPlayListDrawer finderPlayListDrawer = this.f115527d;
        if (finderPlayListDrawer == null) {
            kotlin.jvm.internal.o.o("drawer");
            throw null;
        }
        if (finderPlayListDrawer.getInitParam().f115392d != null) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            qq1.c cVar = qq1.c.MainUI;
            oh5.l[] lVarArr = new oh5.l[11];
            FinderPlayListDrawer finderPlayListDrawer2 = this.f115527d;
            if (finderPlayListDrawer2 == null) {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
            lVarArr[0] = new oh5.l("source_feedid", ah0.v.t(finderPlayListDrawer2.getInitParam().f115389a));
            f3 f3Var = (f3) bv4.n0.c(f3.class);
            FinderPlayListDrawer finderPlayListDrawer3 = this.f115527d;
            if (finderPlayListDrawer3 == null) {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
            long j16 = finderPlayListDrawer3.getInitParam().f115389a;
            oh5.g gVar = this.f115538o;
            al2 al2Var = (al2) ((oh5.n) gVar).getValue();
            lVarArr[1] = new oh5.l("session_buffer", f3Var.Md(j16, al2Var != null ? al2Var.getInteger(5) : 0));
            al2 al2Var2 = (al2) ((oh5.n) gVar).getValue();
            lVarArr[2] = new oh5.l("finder_tab_context_id", al2Var2 != null ? al2Var2.getString(2) : null);
            al2 al2Var3 = (al2) ((oh5.n) gVar).getValue();
            lVarArr[3] = new oh5.l("finder_context_id", al2Var3 != null ? al2Var3.getString(1) : null);
            lVarArr[4] = new oh5.l("comment_scene", Integer.valueOf(u51.p.CTRL_INDEX));
            FinderPlayListDrawer finderPlayListDrawer4 = this.f115527d;
            if (finderPlayListDrawer4 == null) {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
            ss0 ss0Var = finderPlayListDrawer4.getInitParam().f115392d;
            lVarArr[5] = new oh5.l("collection_id", ah0.v.t(ss0Var != null ? ss0Var.getLong(0) : 0L));
            FinderPlayListDrawer finderPlayListDrawer5 = this.f115527d;
            if (finderPlayListDrawer5 == null) {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
            ss0 ss0Var2 = finderPlayListDrawer5.getInitParam().f115392d;
            lVarArr[6] = new oh5.l("collection_feed_num", Integer.valueOf(ss0Var2 != null ? ss0Var2.getInteger(4) : 0));
            FinderPlayListDrawer finderPlayListDrawer6 = this.f115527d;
            if (finderPlayListDrawer6 == null) {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
            lVarArr[7] = new oh5.l("author_finder_username", finderPlayListDrawer6.getInitParam().f115394f);
            FinderPlayListDrawer finderPlayListDrawer7 = this.f115527d;
            if (finderPlayListDrawer7 == null) {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
            lVarArr[8] = new oh5.l("is_intelligent_collection", Integer.valueOf(j42.p.b(finderPlayListDrawer7.getInitParam().f115392d) ? 1 : 0));
            lVarArr[9] = new oh5.l("stay_time_ms", Long.valueOf(System.currentTimeMillis() - this.f115539p));
            FinderPlayListDrawer finderPlayListDrawer8 = this.f115527d;
            if (finderPlayListDrawer8 == null) {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
            ss0 ss0Var3 = finderPlayListDrawer8.getInitParam().f115392d;
            lVarArr[10] = new oh5.l("collection_update_time", ss0Var3 != null ? Integer.valueOf(ss0Var3.getInteger(7)) : null);
            ((kq1.a) vVar).Zb(50144, str, ph5.c1.j(lVarArr), 1, false);
        }
    }

    public final void n(Long l16, di5.l lVar) {
        if (lVar == null) {
            m0 m0Var = this.f115528e;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            m0Var.y();
        }
        kotlinx.coroutines.l.d(this.f115530g, null, null, new d1(this, d(null, -1, l16), lVar, l16, null), 3, null);
    }

    public final void o(long j16, di5.l lVar) {
        if (this.f115524a instanceof MMActivity) {
            ma5.g gVarJ = new g32.n0(j16, h().f115390b, ((Number) ((oh5.n) this.f115534k).getValue()).intValue(), this.f115540q, null, ((Number) ((oh5.n) this.f115533j).getValue()).intValue(), (String) ((oh5.n) this.f115535l).getValue(), (String) ((oh5.n) this.f115536m).getValue(), (String) ((oh5.n) this.f115537n).getValue(), null, (al2) ((oh5.n) this.f115538o).getValue(), 0.0f, 0.0f, 0, 0, null, null, null, h().f115392d, 0, null, null, null, null, null, null, null, 133954048, null).j();
            gVarJ.m((c65.b) this.f115524a);
            gVarJ.s(new j1(this, lVar, j16));
            return;
        }
        m0 m0Var = this.f115528e;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        m0Var.u();
        m0 m0Var2 = this.f115528e;
        if (m0Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        m0Var2.z();
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0092  */
    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader.IFetchDoneListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFetchDone(com.tencent.mm.plugin.finder.feed.model.internal.IResponse r13) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.t1.onFetchDone(com.tencent.mm.plugin.finder.feed.model.internal.IResponse):void");
    }

    public final void p(boolean z16) {
        this.f115543t = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerPresenter", "set downContinue " + z16, null);
    }

    public final void q(boolean z16) {
        this.f115542s = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerPresenter", "set upContinue " + z16, null);
    }

    public final void r(boolean z16) {
        m0 m0Var = this.f115528e;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        View viewO = m0Var.o();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewS = m0Var.s();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewS, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewS.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewS, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m0Var.n().setVisibility(8);
        WxRecyclerAdapter wxRecyclerAdapter = this.f115529f;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
        if (z16) {
            m0 m0Var2 = this.f115528e;
            if (m0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallBack");
                throw null;
            }
            ah0.v.T(200L, new o(m0Var2));
            ah0.v.T(500L, new l0(m0Var2));
        }
        c();
    }
}
