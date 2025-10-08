package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderFeedUiActionEvent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class s9 extends o9 {

    /* renamed from: j, reason: collision with root package name */
    public final int f103129j;

    /* renamed from: k, reason: collision with root package name */
    public FinderContact f103130k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f103131l;

    /* renamed from: m, reason: collision with root package name */
    public Runnable f103132m;

    /* renamed from: n, reason: collision with root package name */
    public final FinderFeedSnsAdHandler$adFeedUiActionListener$1 f103133n;

    /* renamed from: o, reason: collision with root package name */
    public final FinderFeedSnsAdHandler$feedUpdateListener$1 f103134o;

    /* renamed from: p, reason: collision with root package name */
    public final FinderFeedSnsAdHandler$lifecycleObserver$1 f103135p;

    /* renamed from: q, reason: collision with root package name */
    public View f103136q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.feed.FinderFeedSnsAdHandler$adFeedUiActionListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.feed.FinderFeedSnsAdHandler$feedUpdateListener$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.tencent.mm.plugin.finder.feed.FinderFeedSnsAdHandler$lifecycleObserver$1] */
    public s9(MMActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f103129j = R.id.g1y;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f103133n = new IListener<FinderFeedUiActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderFeedSnsAdHandler$adFeedUiActionListener$1
            {
                this.__eventId = 2090220060;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecyclerView recyclerView;
                FinderFeedUiActionEvent event = (FinderFeedUiActionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                s9 s9Var = this.f100285d;
                dl.hb hbVar = event.f51623g;
                int i16 = hbVar.f213017b;
                if (i16 == 10000) {
                    long j16 = hbVar.f213016a;
                    Runnable runnable = s9Var.f103132m;
                    if (runnable != null && (recyclerView = s9Var.f102776g) != null) {
                        recyclerView.removeCallbacks(runnable);
                    }
                    p9 p9Var = new p9(s9Var, j16);
                    s9Var.f103132m = p9Var;
                    RecyclerView recyclerView2 = s9Var.f102776g;
                    if (recyclerView2 != null) {
                        recyclerView2.postDelayed(p9Var, 1000L);
                    }
                    s9Var.j();
                    return true;
                }
                if (i16 == 40001) {
                    long j17 = hbVar.f213016a;
                    if (j17 != s9Var.f102772c) {
                        return true;
                    }
                    s9Var.k(j17, s9Var.f102774e);
                    return true;
                }
                if (i16 == 30000) {
                    s9.e(s9Var, hbVar.f213016a, 3, 2, hbVar.f213018c, hbVar.f213019d);
                    return true;
                }
                if (i16 != 30001) {
                    return true;
                }
                s9.e(s9Var, hbVar.f213016a, 2, 2, hbVar.f213018c, hbVar.f213019d);
                return true;
            }
        };
        this.f103134o = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderFeedSnsAdHandler$feedUpdateListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ka kaVar = event.f51600g;
                if (kaVar != null && kaVar.f213390b == 22) {
                    this.f100286d.j();
                }
                return false;
            }
        };
        this.f103135p = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.feed.FinderFeedSnsAdHandler$lifecycleObserver$1

            /* renamed from: d, reason: collision with root package name */
            public boolean f100287d;

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
            public final void onPause() {
                s9 s9Var = this.f100288e;
                RecyclerView recyclerView = s9Var.f102776g;
                if (recyclerView != null) {
                    recyclerView.removeCallbacks(s9Var.f103132m);
                }
                s9Var.f103131l = s9Var.h(s9Var.f103130k);
                s9Var.f();
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
            public final void onResume() {
                RecyclerView recyclerView;
                androidx.recyclerview.widget.c2 adapter;
                RecyclerView recyclerView2;
                androidx.recyclerview.widget.c2 adapter2;
                androidx.recyclerview.widget.c2 adapter3;
                androidx.recyclerview.widget.c2 adapter4;
                RecyclerView recyclerView3;
                androidx.recyclerview.widget.c2 adapter5;
                if (!this.f100287d) {
                    this.f100287d = true;
                    return;
                }
                s9 s9Var = this.f100288e;
                boolean zH = s9Var.h(s9Var.f103130k);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "changeAdFollowView isFollowCur:" + zH + " isFollowOnLeavePage:" + s9Var.f103131l + ", lastFeedPos=" + s9Var.f102773d, null);
                if (s9Var.f103131l != zH) {
                    RecyclerView recyclerView4 = s9Var.f102776g;
                    int itemCount = (recyclerView4 == null || (adapter5 = recyclerView4.getAdapter()) == null) ? 0 : adapter5.getItemCount();
                    if (zH) {
                        RecyclerView recyclerView5 = s9Var.f102776g;
                        if (recyclerView5 != null && (adapter4 = recyclerView5.getAdapter()) != null) {
                            long itemId = adapter4.getItemId(s9Var.f102773d);
                            Runnable runnable = s9Var.f103132m;
                            if (runnable != null && (recyclerView3 = s9Var.f102776g) != null) {
                                recyclerView3.removeCallbacks(runnable);
                            }
                            p9 p9Var = new p9(s9Var, itemId);
                            s9Var.f103132m = p9Var;
                            RecyclerView recyclerView6 = s9Var.f102776g;
                            if (recyclerView6 != null) {
                                recyclerView6.postDelayed(p9Var, 1000L);
                            }
                        }
                        RecyclerView recyclerView7 = s9Var.f102776g;
                        if (recyclerView7 != null && (adapter3 = recyclerView7.getAdapter()) != null) {
                            adapter3.notifyItemChanged(s9Var.f102773d, new oh5.l(25, 2));
                        }
                        s9Var.j();
                    } else {
                        s9Var.f102775f = false;
                        if (itemCount > 0 && (recyclerView = s9Var.f102776g) != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyItemRangeChanged(0, itemCount, new oh5.l(25, 0));
                        }
                        s9Var.k(s9Var.f102772c, null);
                    }
                    if (itemCount <= 0 || (recyclerView2 = s9Var.f102776g) == null || (adapter2 = recyclerView2.getAdapter()) == null) {
                        return;
                    }
                    adapter2.notifyItemRangeChanged(0, itemCount, new oh5.l(29, 1));
                }
            }
        };
    }

    public static final void e(s9 s9Var, long j16, int i16, int i17, int i18, int i19) {
        int i26 = (j16 == s9Var.f102772c && s9Var.f102775f) ? i18 : i19;
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        MMActivity context = s9Var.f102770a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        f3Var.ef(j16, i16, i17, i26, i18, "", jzVar != null ? jzVar.J3() : null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.o9
    public void a(h42.s ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "onCenterFeedChange", null);
        if (this.f102773d == 0) {
            RecyclerView recyclerView = this.f102776g;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f103132m);
            }
            f();
        }
        if (ev5.f258973l == 0) {
            k(ev5.f258972k, ev5.f258975n);
        }
        this.f102775f = false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.o9
    public void b() {
        MMActivity activity = this.f102770a;
        kotlin.jvm.internal.o.g(activity, "activity");
        h42.c cVarO0 = pp2.k9.O0((pp2.k9) d05.z.f207384a.a(activity).c(pp2.k9.class), 0, 1, null);
        if (cVarO0 != null) {
            cVarO0.d(this.f102778i);
        }
        dead();
        dead();
        activity.getLifecycle().c(this.f103135p);
    }

    @Override // com.tencent.mm.plugin.finder.feed.o9
    public void c(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "onVideoPlayOneMinute", null);
        if (j16 == this.f102772c && !this.f102775f) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "onVideoPlayOneMinute feedId:" + j16, null);
            i(j16);
        }
        this.f102771b = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.o9
    public void d(long j16) {
        if (j16 == this.f102772c && !this.f102775f) {
            i(j16);
        }
        super.d(j16);
    }

    public final void f() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.h3 h3VarL0;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter;
        View viewFindViewById;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "cancelAdAnimView invoke", null);
        View view = this.f103136q;
        if (view != null && (viewFindViewById = view.findViewById(R.id.e9w)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "cancelAdAnimView", null);
            View viewFindViewById2 = view.findViewById(R.id.f41053ee3);
            if (viewFindViewById2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "cancelAdAnimView footer translationY " + viewFindViewById2.getTranslationY() + " footer :0.0", null);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = viewFindViewById2.animate();
                if (viewPropertyAnimatorAnimate != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                viewFindViewById2.setTranslationY(0.0f);
            }
            View viewFindViewById3 = view.findViewById(this.f103129j);
            if (viewFindViewById3 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "cancelAdAnimView seekLayoutId translationY " + viewFindViewById3.getTranslationY() + " seekLayoutId :0.0", null);
                ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewFindViewById3.animate();
                if (viewPropertyAnimatorAnimate2 != null) {
                    viewPropertyAnimatorAnimate2.cancel();
                }
                viewFindViewById3.setTranslationY(0.0f);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "cancelAdAnimView adTip translationY " + viewFindViewById.getTranslationY() + " adTip :0.0", null);
            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = viewFindViewById.animate();
            if (viewPropertyAnimatorAnimate3 != null) {
                viewPropertyAnimatorAnimate3.cancel();
            }
            viewFindViewById.setTranslationY(0.0f);
        }
        if (h(this.f103130k)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedAdHandler", "cancelAdAnimView isFollowed notify adTip gone", null);
            View view2 = this.f103136q;
            if (view2 != null && (recyclerView = this.f102776g) != null && (h3VarL0 = recyclerView.l0(view2)) != null && (recyclerView2 = this.f102776g) != null && (adapter = recyclerView2.getAdapter()) != null) {
                adapter.notifyItemChanged(h3VarL0.getAdapterPosition(), new oh5.l(25, 6));
            }
        }
        this.f103136q = null;
    }

    public final androidx.recyclerview.widget.h3 g(long j16) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.f102776g;
        androidx.recyclerview.widget.c2 adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter == null) {
            return null;
        }
        Iterator it = wxRecyclerAdapter.getData().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((c75.c) it.next()).getItemId() == j16) {
                break;
            }
            i16++;
        }
        if (i16 < 0 || (recyclerView = this.f102776g) == null) {
            return null;
        }
        return recyclerView.o0(i16);
    }

    public final boolean h(FinderContact finderContact) {
        String username;
        jm2.d0 d0Var = jm2.d0.f281076e;
        jm2.d0 d0Var2 = jm2.d0.f281076e;
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        return jm2.d0.c(d0Var2, username, false, true, 2, null);
    }

    public final void i(long j16) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        androidx.recyclerview.widget.h3 h3VarG = g(j16);
        if (h3VarG == null || h3VarG.getAdapterPosition() < 0 || (recyclerView = this.f102776g) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(h3VarG.getAdapterPosition(), new oh5.l(24, 3));
    }

    public final void j() {
        RecyclerView recyclerView = this.f102776g;
        if (recyclerView != null) {
            recyclerView.post(new q9(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(long r17, com.tencent.mm.plugin.finder.storage.FeedData r19) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.s9.k(long, com.tencent.mm.plugin.finder.storage.FeedData):void");
    }
}
