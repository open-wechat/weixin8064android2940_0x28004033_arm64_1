package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingFinderProfileEvent;
import com.tencent.mm.plugin.finder.convert.us;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;
import wq4.eq0;
import wq4.g81;

/* loaded from: classes2.dex */
public final class FinderProfileTingAudioUIC extends kl {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f116548i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116549m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116550n;

    /* renamed from: o, reason: collision with root package name */
    public FinderProfileTingAudioListLoader f116551o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116552p;

    /* renamed from: q, reason: collision with root package name */
    public long f116553q;

    /* renamed from: r, reason: collision with root package name */
    public long f116554r;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f116555s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileTingAudioUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116548i = oh5.h.a(new xi(this));
        this.f116549m = oh5.h.a(new vi(this));
        this.f116550n = oh5.h.a(new si(this));
        this.f116552p = oh5.h.a(new li(this));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f116555s = new IListener<TingFinderProfileEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioUIC$tingFinderProfileEvent$1
            {
                this.__eventId = 1837692789;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TingFinderProfileEvent event = (TingFinderProfileEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTingAudioUIC", "tingFinderProfileEvent type " + event.f52234g.f214608a + ", listType = " + event.f52234g.f214609b, null);
                if (kotlin.jvm.internal.o.b(event.f52234g.f214608a, "refreshList") && kotlin.jvm.internal.o.b(event.f52234g.f214609b, "audio")) {
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    wi wiVar = new wi(this.f116556d);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(wiVar, 1000L, false);
                }
                return false;
            }
        };
    }

    public static final y32.s0 E3(FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        return (y32.s0) ((oh5.n) finderProfileTingAudioUIC.f116548i).getValue();
    }

    public final String F3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void G3() {
        g32.n6 n6Var;
        View view;
        TextView textView;
        androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) ((oh5.n) this.f116550n).getValue()).getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerAdapter<com.tencent.mm.plugin.finder.model.RVFeed>");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        Fragment fragment = getFragment();
        FinderProfileTingAudioFragment finderProfileTingAudioFragment = fragment instanceof FinderProfileTingAudioFragment ? (FinderProfileTingAudioFragment) fragment : null;
        if (finderProfileTingAudioFragment == null || (n6Var = finderProfileTingAudioFragment.f116546t) == null) {
            return;
        }
        long j16 = this.f116553q;
        if (j16 != 0) {
            c75.n0.f0(wxRecyclerAdapter, j16, false, 2, null);
        }
        long j17 = this.f116554r;
        if (j17 != 0) {
            c75.n0.f0(wxRecyclerAdapter, j17, false, 2, null);
        }
        if ((n6Var.O() || n6Var.P()) && isSelf() && isSelfFlag()) {
            if (n6Var.U()) {
                View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f45136b75, (ViewGroup) null);
                View viewFindViewById = findViewById(R.id.m7g);
                int[] iArr = new int[2];
                viewFindViewById.getLocationOnScreen(iArr);
                viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), B3(iArr[1]), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
                if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(R.id.fyt)) != null) {
                    com.tencent.mm.ui.tools.l6.a(textView);
                    textView.setOnClickListener(new ni(n6Var, this));
                }
                kotlin.jvm.internal.o.d(viewInflate);
                this.f116553q = ((c75.b0) wxRecyclerAdapter.P(viewInflate, 1, false)).getItemId();
            } else {
                g81 g81VarS = n6Var.S();
                com.tencent.mm.protobuf.f fVar = n6Var.f235599i.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAudioUserPageResponse");
                g81 g81Var = ((eq0) fVar).f398394q;
                if (((n6Var.O() && g81VarS != null) || (n6Var.P() && g81Var != null)) && isSelf() && isSelfFlag()) {
                    View viewInflate2 = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b76, (ViewGroup) null);
                    TextView textView2 = (TextView) viewInflate2.findViewById(R.id.f41442g00);
                    if (textView2 != null) {
                        com.tencent.mm.ui.tools.l6.a(textView2);
                        if (!n6Var.O() || g81VarS == null) {
                            textView2.setVisibility(8);
                            StringBuilder sb6 = new StringBuilder("gotoLiteApp canPostTingMusic:");
                            sb6.append(n6Var.O());
                            sb6.append(' ');
                            sb6.append(g81VarS != null);
                            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileTingAudioUIC", sb6.toString(), null);
                        } else {
                            textView2.setVisibility(0);
                            textView2.setOnClickListener(new oi(this, g81VarS));
                        }
                    }
                    TextView textView3 = (TextView) viewInflate2.findViewById(R.id.fzc);
                    if (textView3 != null) {
                        com.tencent.mm.ui.tools.l6.a(textView3);
                        textView3.setText(textView3.getContext().getResources().getString(R.string.ez5));
                        if (!n6Var.P() || g81Var == null) {
                            textView3.setVisibility(8);
                            StringBuilder sb7 = new StringBuilder("gotoLiteApp canShowMusicManageEntrance:");
                            sb7.append(n6Var.P());
                            sb7.append(' ');
                            sb7.append(g81Var != null);
                            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileTingAudioUIC", sb7.toString(), null);
                        } else {
                            textView3.setVisibility(0);
                            textView3.setOnClickListener(new pi(this, g81Var));
                        }
                    }
                    this.f116554r = ((c75.b0) wxRecyclerAdapter.P(viewInflate2, 0, false)).getItemId();
                }
            }
            if (n6Var.U()) {
                i75.c loadMoreFooter = getRlLayout().getLoadMoreFooter();
                view = loadMoreFooter != null ? loadMoreFooter.getView() : null;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    View view2 = view;
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC", "initAudioPostLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC", "initAudioPostLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                getRlLayout().z(false);
                return;
            }
            i75.c loadMoreFooter2 = getRlLayout().getLoadMoreFooter();
            view = loadMoreFooter2 != null ? loadMoreFooter2.getView() : null;
            if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view3 = view;
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC", "initAudioPostLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingAudioUIC", "initAudioPostLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            getRlLayout().z(true);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b_i;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.f116549m).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.dft);
        if (textView != null) {
            textView.setText(getString(R.string.f09));
        }
        int intExtra = getIntent().getIntExtra("key_enter_profile_type", 0);
        String strF3 = F3();
        String strE = np2.c.e(getContext());
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioFragment");
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader = new FinderProfileTingAudioListLoader(0, intExtra, strF3, strE, al2VarJ3, ((FinderProfileTingAudioFragment) fragment).f116547u);
        finderProfileTingAudioListLoader.f101749n = new qi(this, finderProfileTingAudioListLoader);
        this.f116551o = finderProfileTingAudioListLoader;
        Dispatcher.register$default(finderProfileTingAudioListLoader, (ki) ((oh5.n) this.f116552p).getValue(), false, 2, null);
        if (isSelf() && isSelfFlag()) {
            this.f116555s.alive();
        }
        getRlLayout().setOnSimpleAction(new ri(this));
        oh5.g gVar = this.f116550n;
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) gVar).getValue();
        c75.s sVar = new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioUIC$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                boolean z16 = false;
                if (type != nj2.c.class.hashCode()) {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderProfileTingAudioUIC", "type invalid", new Object[0]);
                    return new com.tencent.mm.plugin.finder.convert.l2();
                }
                if (this.this$0.isSelf() && this.this$0.isSelfFlag()) {
                    z16 = true;
                }
                return new us(z16);
            }
        };
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader2 = this.f116551o;
        if (finderProfileTingAudioListLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, finderProfileTingAudioListLoader2.getDataList(), false);
        wxRecyclerAdapter.f20416o = new mi(wxRecyclerAdapter, this);
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        G3();
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader3 = this.f116551o;
        if (finderProfileTingAudioListLoader3 != null) {
            BaseFeedLoader.requestInit$default(finderProfileTingAudioListLoader3, false, 1, null);
        } else {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader = this.f116551o;
        if (finderProfileTingAudioListLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        finderProfileTingAudioListLoader.unregister((ki) ((oh5.n) this.f116552p).getValue());
        if (isSelf() && isSelfFlag()) {
            this.f116555s.dead();
        }
    }
}
