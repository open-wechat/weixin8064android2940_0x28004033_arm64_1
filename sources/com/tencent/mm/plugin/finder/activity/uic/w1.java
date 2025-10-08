package com.tencent.mm.plugin.finder.activity.uic;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedStickyEvent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.feed.c00;
import com.tencent.mm.plugin.finder.feed.i00;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import wq4.al2;
import wq4.sw0;
import wq4.vb5;

/* loaded from: classes2.dex */
public abstract class w1 extends FinderBaseContentUIC {

    /* renamed from: p, reason: collision with root package name */
    public c00 f96475p;

    /* renamed from: q, reason: collision with root package name */
    public i00 f96476q;

    /* renamed from: r, reason: collision with root package name */
    public FinderTopicFeedLoader f96477r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f96478s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f96479t;

    /* renamed from: u, reason: collision with root package name */
    public ProgressBar f96480u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void L3(FeedStickyEvent feedStickyEvent) {
        if (feedStickyEvent != null && feedStickyEvent.f51599g.f213265a == 1001 && this.f96033d == 1) {
            c00 c00Var = this.f96475p;
            if (c00Var != null) {
                c00Var.t();
            } else {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void M3() {
        TextView textView = this.f96478s;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void N3(sw0 sw0Var) {
        setCoveredStyle();
    }

    public final int O3() {
        Fragment fragment = getFragment();
        FinderActivityFragment finderActivityFragment = fragment instanceof FinderActivityFragment ? (FinderActivityFragment) fragment : null;
        if (finderActivityFragment != null) {
            return finderActivityFragment.f96044t;
        }
        return 0;
    }

    public final i00 P3() {
        i00 i00Var = this.f96476q;
        if (i00Var != null) {
            return i00Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    public void Q3() {
    }

    public void R3() {
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View view;
        View view2;
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.d(fragment);
        d05.z zVar = d05.z.f207384a;
        final al2 al2VarJ3 = ((jz) zVar.b(fragment).a(jz.class)).J3();
        if (J3()) {
            final int iB3 = B3(this.f96033d);
            final String str = this.f96034e;
            final String str2 = this.f96035f;
            FinderTopicFeedLoader finderTopicFeedLoader = new FinderTopicFeedLoader(this, iB3, str, al2VarJ3, str2) { // from class: com.tencent.mm.plugin.finder.activity.uic.FinderTopicContentUIC$FinderNewestLoader
                public final /* synthetic */ w1 C;

                {
                    kotlin.jvm.internal.o.g(str, "topicContent");
                    this.C = this;
                }

                @Override // com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader
                public void d(int i16, vb5 vb5Var) {
                    super.d(i16, vb5Var);
                    this.C.R3();
                }

                @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, im2.u0
                public void onPostStart(long j16) {
                    super.onPostStart(j16);
                    w1 w1Var = this.C;
                    FinderTabUIC.h4(w1Var.E3(), w1Var.D3(), false, 2, null);
                }
            };
            finderTopicFeedLoader.initFromCache(getIntent());
            finderTopicFeedLoader.f101809s = this.f96036g;
            finderTopicFeedLoader.f101810t = this.f96037h;
            finderTopicFeedLoader.f101811u = this.f96033d;
            finderTopicFeedLoader.f101804n = Long.valueOf(getIntent().getLongExtra("key_feed_ref_id", 0L));
            finderTopicFeedLoader.f101800g = O3();
            this.f96477r = finderTopicFeedLoader;
        } else {
            final int iB32 = B3(this.f96033d);
            final String str3 = this.f96034e;
            final String str4 = this.f96035f;
            FinderTopicFeedLoader finderTopicFeedLoader2 = new FinderTopicFeedLoader(this, iB32, str3, al2VarJ3, str4) { // from class: com.tencent.mm.plugin.finder.activity.uic.FinderTopicContentUIC$FinderHottestFeedLoader
                public final /* synthetic */ w1 C;

                {
                    kotlin.jvm.internal.o.g(str3, "topicContent");
                    this.C = this;
                }

                @Override // com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader
                public void d(int i16, vb5 vb5Var) {
                    super.d(i16, vb5Var);
                    this.C.R3();
                }

                @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
                public void onFeedUpdateEventCallback(FeedUpdateEvent event) {
                    kotlin.jvm.internal.o.g(event, "event");
                    super.onFeedUpdateEventCallback(event);
                }

                @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
                public void onFetchRefreshDone(IResponse response) {
                    kotlin.jvm.internal.o.g(response, "response");
                    super.onFetchRefreshDone(response);
                    this.C.Q3();
                }
            };
            finderTopicFeedLoader2.initFromCache(getIntent());
            finderTopicFeedLoader2.f101809s = this.f96036g;
            finderTopicFeedLoader2.f101810t = this.f96037h;
            finderTopicFeedLoader2.f101811u = this.f96033d;
            finderTopicFeedLoader2.f101804n = Long.valueOf(getIntent().getLongExtra("key_feed_ref_id", 0L));
            finderTopicFeedLoader2.f101800g = O3();
            this.f96477r = finderTopicFeedLoader2;
        }
        StringBuilder sb6 = new StringBuilder("feedLoader : ");
        FinderTopicFeedLoader finderTopicFeedLoader3 = this.f96477r;
        if (finderTopicFeedLoader3 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        sb6.append(finderTopicFeedLoader3);
        sb6.append(" this.innerTabType : ");
        FinderTopicFeedLoader finderTopicFeedLoader4 = this.f96477r;
        if (finderTopicFeedLoader4 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        sb6.append(finderTopicFeedLoader4.f101811u);
        m2.j(d05.o.TAG, sb6.toString(), null);
        int iG3 = G3();
        int iC3 = C3();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        FinderTopicFeedLoader finderTopicFeedLoader5 = this.f96477r;
        if (finderTopicFeedLoader5 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        c00 c00Var = new c00(mMActivity, 2, iC3, finderTopicFeedLoader5);
        String str5 = this.f96034e;
        kotlin.jvm.internal.o.g(str5, "<set-?>");
        c00Var.f100572o = str5;
        c00Var.f100570m = iG3;
        O3();
        this.f96475p = c00Var;
        int i16 = this.f96033d;
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        i00 i00Var = new i00((MMActivity) activity2, 2, iC3, false, K3(), null, 40, null);
        String str6 = this.f96034e;
        kotlin.jvm.internal.o.g(str6, "<set-?>");
        i00Var.G = str6;
        i00Var.E = iG3;
        i00Var.Q = O3();
        Fragment fragment2 = getFragment();
        RefreshLoadMoreLayout rlLayout = (fragment2 == null || (view2 = fragment2.getView()) == null) ? null : (RefreshLoadMoreLayout) view2.findViewById(R.id.m6e);
        if (rlLayout == null) {
            rlLayout = I3().f429106b;
            kotlin.jvm.internal.o.f(rlLayout, "rlLayout");
        }
        i00Var.f101166n = rlLayout;
        rlLayout.setSuperNestedScroll(true);
        if (getIntent().getBooleanExtra("key_has_cover", false)) {
            i00Var.f101166n.setBackgroundResource(R.color.a9e);
        }
        i00Var.K = i16;
        Fragment fragment3 = getFragment();
        i00Var.N = (fragment3 == null || (view = fragment3.getView()) == null) ? null : view.findViewById(R.id.f40819dg3);
        this.f96476q = i00Var;
        i00 i00VarP3 = P3();
        c00 c00Var2 = this.f96475p;
        if (c00Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        i00VarP3.f101168p = c00Var2;
        if (c00Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        c00Var2.n(P3());
        Fragment fragment4 = getFragment();
        if (fragment4 != null) {
            i00 i00VarP32 = P3();
            androidx.lifecycle.c1 c1VarA = zVar.b(fragment4).a(jz.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            h42.n nVarM3 = ((jz) c1VarA).M3(-1);
            if (nVarM3 != null) {
                nVarM3.d(i00VarP32.f101166n.getRecyclerView());
            }
            i00VarP32.L = fragment4;
            ((gu) zVar.b(fragment4).a(gu.class)).C3("activityid", ah0.v.t(this.f96036g));
        }
        this.f96478s = (TextView) getActivity().findViewById(R.id.m2g);
        this.f96479t = (FrameLayout) getActivity().findViewById(R.id.f40819dg3);
        this.f96480u = (ProgressBar) getActivity().findViewById(R.id.f39359ji);
        TextView textView = this.f96478s;
        if (textView != null) {
            textView.setOnClickListener(new v1(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        int iL3 = E3().L3();
        int i16 = this.f96033d;
        if (i16 - 1 == iL3) {
            FinderTopicFeedLoader finderTopicFeedLoader = this.f96477r;
            if (finderTopicFeedLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            finderTopicFeedLoader.f101812v = i16;
        }
        StringBuilder sb6 = new StringBuilder("onPause check visible activeIndex :");
        sb6.append(iL3);
        sb6.append(" empty View :");
        View viewP = P3().p();
        sb6.append(viewP != null ? Integer.valueOf(viewP.getVisibility()) : null);
        m2.j(d05.o.TAG, sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC, com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        super.onPreDestroyed();
        c00 c00Var = this.f96475p;
        if (c00Var != null) {
            c00Var.onDetach();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        m2.j(d05.o.TAG, "onResume", null);
        FinderTopicFeedLoader finderTopicFeedLoader = this.f96477r;
        if (finderTopicFeedLoader != null) {
            finderTopicFeedLoader.f101812v = -1;
        } else {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void setCoveredStyle() {
        String string;
        sw0 sw0Var = this.f96038i;
        if (sw0Var == null || (string = sw0Var.getString(5)) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            return;
        }
        TextView textView = (TextView) P3().f101166n.findViewById(R.id.ili);
        if (textView != null) {
            textView.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        }
        View viewFindViewById = P3().f101166n.findViewById(R.id.i0a);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_1));
        }
        View viewFindViewById2 = P3().f101166n.findViewById(R.id.m3v);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_1));
        }
        View viewFindViewById3 = P3().f101166n.findViewById(R.id.bdv);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackgroundResource(R.drawable.f38441ys);
        }
        TextView textView2 = (TextView) P3().f101166n.findViewById(R.id.dft);
        if (textView2 != null) {
            textView2.setTextColor(getContext().getResources().getColor(R.color.f36083u6));
        }
        TextView textView3 = (TextView) P3().f101166n.findViewById(R.id.m2g);
        if (textView3 != null) {
            textView3.setTextColor(getContext().getResources().getColor(R.color.f36083u6));
        }
    }
}
