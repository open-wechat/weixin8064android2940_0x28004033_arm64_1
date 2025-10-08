package com.tencent.mm.plugin.finder.activity.uic;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.autogen.events.FeedStickyEvent;
import com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.feed.a2;
import com.tencent.mm.plugin.finder.feed.b2;
import com.tencent.mm.plugin.finder.feed.e2;
import com.tencent.mm.plugin.finder.feed.g2;
import com.tencent.mm.plugin.finder.feed.k2;
import com.tencent.mm.plugin.finder.feed.l2;
import com.tencent.mm.plugin.finder.feed.n2;
import com.tencent.mm.plugin.finder.feed.q2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.cd0;
import com.tencent.mm.plugin.finder.storage.dd0;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.m20;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.pb;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import hi2.z1;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import pp2.qa;
import t42.l7;
import to2.c2;
import to2.d2;
import wq4.al2;
import wq4.sw0;
import wq4.ws3;

/* loaded from: classes2.dex */
public class u1 extends FinderBaseContentUIC {

    /* renamed from: p, reason: collision with root package name */
    public hi2.a1 f96464p;

    /* renamed from: q, reason: collision with root package name */
    public l2 f96465q;

    /* renamed from: r, reason: collision with root package name */
    public q2 f96466r;

    /* renamed from: s, reason: collision with root package name */
    public final s1 f96467s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f96467s = new s1();
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void L3(FeedStickyEvent feedStickyEvent) {
        if (feedStickyEvent != null && feedStickyEvent.f51599g.f213265a == 1001 && this.f96033d == 1) {
            l2 l2Var = this.f96465q;
            if (l2Var == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            hi2.a1 a1Var = l2Var.f102684e;
            a1Var.getClass();
            d05.e.launch$default(a1Var, null, null, new hi2.x0(a1Var, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void M3() {
        q2 q2Var = this.f96466r;
        if (q2Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        TextView textView = q2Var.f102934v;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void N3(sw0 sw0Var) {
        String string;
        q2 q2Var = this.f96466r;
        if (q2Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (sw0Var == null || (string = sw0Var.getString(5)) == null) {
            string = "";
        }
        q2Var.j(string);
    }

    public final int O3() {
        Fragment fragment = getFragment();
        FinderActivityFragment finderActivityFragment = fragment instanceof FinderActivityFragment ? (FinderActivityFragment) fragment : null;
        if (finderActivityFragment != null) {
            return finderActivityFragment.f96044t;
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC, com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ado;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        c75.s sVar;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        View view;
        View view2;
        super.onCreate(bundle);
        m2.j("FinderCampaignContentUIC", "topic:" + this.f96034e + " topicType:7 tabType:" + this.f96033d + " eventTopicId:" + this.f96036g + " encryptedEventTopicId:" + this.f96037h, null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        q2 q2Var = new q2((MMActivity) activity, 2, 59, false, this instanceof i22.j0, null, 40, null);
        String str = this.f96034e;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        q2Var.f102926n = str;
        q2Var.f102925m = 7;
        Fragment fragment = getFragment();
        RefreshLoadMoreLayout rlLayout = (fragment == null || (view2 = fragment.getView()) == null) ? null : (RefreshLoadMoreLayout) view2.findViewById(R.id.m6e);
        if (rlLayout == null) {
            rlLayout = I3().f429106b;
            kotlin.jvm.internal.o.f(rlLayout, "rlLayout");
        }
        q2Var.f100461g = rlLayout;
        rlLayout.setSuperNestedScroll(true);
        if (getIntent().getBooleanExtra("key_has_cover", false)) {
            q2Var.f100461g.setBackgroundResource(R.color.a9e);
        }
        q2Var.f102929q = this.f96033d;
        q2Var.f102933u = O3();
        Fragment fragment2 = getFragment();
        q2Var.f102931s = (fragment2 == null || (view = fragment2.getView()) == null) ? null : view.findViewById(R.id.f40819dg3);
        this.f96466r = q2Var;
        long longExtra = getIntent().getLongExtra("key_feed_ref_id", 0L);
        Fragment fragment3 = getFragment();
        kotlin.jvm.internal.o.d(fragment3);
        d05.z zVar = d05.z.f207384a;
        al2 al2VarJ3 = ((jz) zVar.b(fragment3).a(jz.class)).J3();
        int iO3 = O3();
        int i16 = this.f96033d;
        ws3 ws3Var = new ws3();
        ws3Var.set(0, Integer.valueOf(getIntent().getIntExtra("KEY_JSAPI_SOURCE_TYPE", 0)));
        String stringExtra = getIntent().getStringExtra("KEY_JSAPI_SOURCE_BUFFER");
        if (stringExtra != null) {
            ws3Var.set(1, stringExtra);
        }
        String strB = c2.b(d2.f366195g, this.f96036g, this.f96037h, null, iO3, i16, 4, null);
        f22.a aVar = new f22.a(B3(this.f96033d), this.f96036g, Long.valueOf(longExtra), this.f96037h, this.f96033d, null, al2VarJ3, this.f96035f, strB, O3(), ws3Var);
        f22.d dVar = new f22.d(strB);
        m2.j("FinderCampaignContentUIC", "finderEventTopicId:" + this.f96036g + " refObjectId:" + longExtra + " cacheKey:" + strB + " tabType:" + this.f96033d + ' ', null);
        q2 q2Var2 = this.f96466r;
        if (q2Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        z1 z1Var = new z1(q2Var2.f100461g, true, null, null);
        Fragment fragment4 = getFragment();
        kotlin.jvm.internal.o.d(fragment4);
        androidx.lifecycle.c1 c1VarA = zVar.b(fragment4).a(hi2.a1.class);
        kotlin.jvm.internal.o.e(c1VarA, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.newloader.Loader<T of com.tencent.mm.plugin.finder.newloader.Loader.LoaderBuilder>");
        hi2.a1 a1Var = (hi2.a1) c1VarA;
        a1Var.f261757f = dVar;
        a1Var.f261758g = null;
        a1Var.f261759h = aVar;
        a1Var.f261760i = aVar;
        a1Var.f261761m = aVar;
        a1Var.f261762n = z1Var;
        this.f96464p = a1Var;
        Fragment fragment5 = getFragment();
        kotlin.jvm.internal.o.d(fragment5);
        r1 r1Var = new r1(this, a1Var, fragment5, O3());
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.a(r1Var);
        r1Var.f261856h.alive();
        r1Var.f261858m.alive();
        r1Var.f261859n.alive();
        r1Var.f261857i.alive();
        r1Var.f261861p.alive();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity2;
        hi2.a1 a1Var2 = this.f96464p;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("newLoader");
            throw null;
        }
        l2 l2Var = new l2(mMActivity, 2, 59, a1Var2);
        String str2 = this.f96034e;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        l2Var.f101391m = str2;
        l2Var.f101390i = 7;
        O3();
        this.f96465q = l2Var;
        Fragment fragment6 = getFragment();
        if (fragment6 != null) {
            q2 q2Var3 = this.f96466r;
            if (q2Var3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            androidx.lifecycle.c1 c1VarA2 = zVar.b(fragment6).a(jz.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            h42.n nVarM3 = ((jz) c1VarA2).M3(-1);
            if (nVarM3 != null) {
                nVarM3.d(q2Var3.f100461g.getRecyclerView());
            }
            q2Var3.f102930r = fragment6;
            ((gu) zVar.b(fragment6).a(gu.class)).C3("activityid", ah0.v.t(this.f96036g));
        }
        q2 q2Var4 = this.f96466r;
        if (q2Var4 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        final l2 l2Var2 = this.f96465q;
        if (l2Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        q2Var4.f100460f = l2Var2;
        l2Var2.f102685f = q2Var4;
        hi2.a1 a1Var3 = l2Var2.f102684e;
        List list = a1Var3.f261755d;
        kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.model.RVFeed>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.plugin.finder.model.RVFeed> }");
        ArrayList arrayList = (ArrayList) list;
        RecyclerView recyclerView = q2Var4.f100461g.getRecyclerView();
        MMActivity context = q2Var4.f100458d;
        kotlin.jvm.internal.o.g(context, "context");
        jd0 jd0Var = q2Var4.f102937y;
        RecyclerView.LayoutManager layoutManagerD = jd0Var.d(context);
        kotlin.jvm.internal.o.g(layoutManagerD, "<set-?>");
        q2Var4.f100463i = layoutManagerD;
        pb pbVar = FinderLikeDrawer.D;
        Window window = context.getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        pbVar.a(context, window, 1, false);
        RecyclerView.LayoutManager layoutManager = q2Var4.f100463i;
        if (layoutManager == null) {
            kotlin.jvm.internal.o.o("finderManager");
            throw null;
        }
        recyclerView.setLayoutManager(layoutManager);
        final l2 l2Var3 = (l2) q2Var4.e();
        if (l2Var3.f101390i == 7) {
            sVar = new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderCampaignFeedUIContract$TopicFeedPresenter$buildCampaignConvert$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (type == -5) {
                        return new com.tencent.mm.plugin.finder.convert.ug();
                    }
                    if (type == -3) {
                        return new com.tencent.mm.plugin.finder.convert.xi();
                    }
                    if (type == 2) {
                        com.tencent.mm.plugin.finder.convert.cg cgVar = new com.tencent.mm.plugin.finder.convert.cg(0, null, null, null, 15, null);
                        cgVar.f98762o = l2Var3.f101392n;
                        cgVar.f98756f.f338000a = false;
                        return cgVar;
                    }
                    if (type != 4 && type != 9) {
                        if (type == 3001) {
                            com.tencent.mm.plugin.finder.convert.cg cgVar2 = new com.tencent.mm.plugin.finder.convert.cg(0, null, null, null, 15, null);
                            cgVar2.f98762o = l2Var3.f101392n;
                            cgVar2.f98756f.f338000a = false;
                            return cgVar2;
                        }
                        if (type != 3002) {
                            return new com.tencent.mm.plugin.finder.convert.l2();
                        }
                    }
                    com.tencent.mm.plugin.finder.convert.mj mjVar = new com.tencent.mm.plugin.finder.convert.mj(0, null, null, null, 15, null);
                    mjVar.f98762o = l2Var3.f101392n;
                    mjVar.f98756f.f338000a = false;
                    return mjVar;
                }
            };
        } else {
            final e2 e2Var = new e2(l2Var3);
            final g2 g2Var = new g2(l2Var3);
            sVar = new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderCampaignFeedUIContract$TopicFeedPresenter$buildItemCoverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new m20(l2Var3.f102683d, null, 0, null, 14, null).h(type, e2Var, g2Var);
                }
            };
        }
        com.tencent.mm.plugin.finder.feed.o1 o1Var = new com.tencent.mm.plugin.finder.feed.o1(arrayList, q2Var4, sVar, false);
        q2Var4.f100462h = o1Var;
        recyclerView.setAdapter(o1Var);
        recyclerView.N(new cd0((dd0) jd0Var));
        WxRecyclerAdapter wxRecyclerAdapter = q2Var4.f100462h;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.f20416o = new com.tencent.mm.plugin.finder.feed.p1(q2Var4);
        q2Var4.f100461g.setActionCallback(new com.tencent.mm.plugin.finder.feed.u1(q2Var4));
        jz jzVar = (jz) zVar.a(context).a(jz.class);
        int i17 = q2Var4.f100459e;
        h42.n nVarM32 = jzVar.M3(i17);
        if (nVarM32 != null) {
            nVarM32.d(recyclerView);
        }
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new com.tencent.mm.plugin.finder.feed.y1(q2Var4));
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.x0().p()).intValue() == 1) {
            recyclerView.f(new l7("Finder.FinderBaseGridFeedUIContract.ViewCallback", new com.tencent.mm.plugin.finder.feed.v1(q2Var4)));
        }
        androidx.lifecycle.c1 c1VarA3 = zVar.a(context).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
        jz jzVar2 = (jz) c1VarA3;
        al2 al2VarK3 = jzVar2.Y3() ? jzVar2.K3(i17) : jzVar2.J3();
        boolean zF = q2Var4.f(al2VarK3);
        a2 a2Var = a2.f100368d;
        if (zF) {
            c75.o.b(recyclerView, new com.tencent.mm.plugin.finder.feed.z1(al2VarK3, null, null), a2Var);
        }
        if (q2Var4.f(al2VarK3)) {
            c75.o.b(recyclerView, new com.tencent.mm.plugin.finder.feed.z1(al2VarK3, new com.tencent.mm.plugin.finder.feed.x1(q2Var4, al2VarK3), new com.tencent.mm.plugin.finder.feed.w1(q2Var4, al2VarK3)), a2Var);
        } else if (((Number) a20Var.d0().p()).intValue() == 1) {
            q2Var4.e().f102687h.b(recyclerView, al2VarK3);
        }
        q2Var4.f102934v = (TextView) context.findViewById(R.id.m2g);
        q2Var4.f102935w = (FrameLayout) context.findViewById(R.id.f40819dg3);
        q2Var4.f102936x = (ProgressBar) context.findViewById(R.id.f39359ji);
        TextView textView = q2Var4.f102934v;
        if (textView != null) {
            textView.setOnClickListener(new n2(q2Var4));
        }
        b2 b2Var = l2Var2.f102685f;
        if (b2Var != null && (refreshLoadMoreLayout = b2Var.f100461g) != null) {
            l2Var2.f102686g = new z1(refreshLoadMoreLayout, true, new com.tencent.mm.plugin.finder.feed.k1(l2Var2), new com.tencent.mm.plugin.finder.feed.l1(l2Var2));
        }
        z1 z1Var2 = l2Var2.f102686g;
        if (z1Var2 != null) {
            a1Var3.f261762n = z1Var2;
            a1Var3.E3(new com.tencent.mm.plugin.finder.feed.m1(z1Var2));
        }
        b2 b2Var2 = l2Var2.f102685f;
        if (b2Var2 != null) {
            if (l2Var2.f101390i == 7) {
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                IListener<ActivityFeedRemoveEvent> iListener = new IListener<ActivityFeedRemoveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderCampaignFeedUIContract$TopicFeedPresenter$initListener$1
                    {
                        this.__eventId = -478908231;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        ActivityFeedRemoveEvent event = (ActivityFeedRemoveEvent) iEvent;
                        kotlin.jvm.internal.o.g(event, "event");
                        ah0.v.V(new h2(event, l2Var2));
                        return false;
                    }
                };
                l2Var2.f101393o = iListener;
                iListener.alive();
            }
            a1Var3.E3(new k2(l2Var2));
            b2Var2.getRecyclerView();
            ((fg2.s0) ((dc5.e) d05.u.f207372a.e(dc5.g.class).c(dc5.e.class))).A3(l2Var2.f102683d);
        }
        d05.e.launch$default(a1Var3, null, null, new hi2.m0(a1Var3, null), 3, null);
        q2 q2Var5 = this.f96466r;
        if (q2Var5 != null) {
            q2Var5.getRecyclerView().f(this.f96467s);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        q2 q2Var = this.f96466r;
        if (q2Var != null) {
            qa.K3(qaVar, q2Var.getRecyclerView(), yc2.u1.f434586f, "59", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC, com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        super.onPreDestroyed();
        l2 l2Var = this.f96465q;
        if (l2Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        l2Var.onDetach();
        q2 q2Var = this.f96466r;
        if (q2Var != null) {
            q2Var.getRecyclerView().U0(this.f96467s);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        q2 q2Var = this.f96466r;
        if (q2Var != null) {
            qa.K3(qaVar, q2Var.getRecyclerView(), yc2.u1.f434586f, "59", yc2.w.f434643e, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public void setCoveredStyle() {
        getRootView().post(new t1(this));
    }
}
