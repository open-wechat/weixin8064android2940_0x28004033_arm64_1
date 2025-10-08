package com.tencent.mm.plugin.finder.feed.ui.fragment;

import android.view.View;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderRecommendReasonLoader;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.feed.vp;
import com.tencent.mm.plugin.finder.feed.wp;
import com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import g32.g1;
import i52.o0;
import i52.p0;
import i52.q0;
import i52.r0;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONException;
import ph5.o1;
import t42.l7;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/fragment/FinderRecommendReasonFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Lcom/tencent/mm/plugin/finder/feed/wp;", "Lcom/tencent/mm/plugin/finder/feed/vp;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRecommendReasonFragment extends FinderBaseGridFeedFragment<wp, vp> {

    /* renamed from: z, reason: collision with root package name */
    public static final ConcurrentHashMap f104302z = new ConcurrentHashMap();

    /* renamed from: u, reason: collision with root package name */
    public vp f104303u;

    /* renamed from: v, reason: collision with root package name */
    public wp f104304v;

    /* renamed from: w, reason: collision with root package name */
    public View f104305w;

    /* renamed from: x, reason: collision with root package name */
    public BaseFinderFeedLoader f104306x;

    /* renamed from: y, reason: collision with root package name */
    public String f104307y;

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return o1.a(jz.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    public int W() {
        return 336;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public t0 e0() {
        vp vpVar = this.f104303u;
        if (vpVar != null) {
            return vpVar;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public j1 f0() {
        wp wpVar = this.f104304v;
        if (wpVar != null) {
            return wpVar;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.dnm;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void j0(View view) throws JSONException {
        o.g(view, "view");
        f104302z.clear();
        z zVar = z.f207384a;
        al2 al2VarJ3 = ((jz) zVar.b(this).a(jz.class)).J3();
        c1 c1VarA = zVar.b(this).a(jz.class);
        o.f(c1VarA, "get(...)");
        jz.X3((jz) c1VarA, 336, 3, null, 4, null);
        this.f104305w = view.findViewById(R.id.sa9);
        FinderRecommendReasonLoader finderRecommendReasonLoader = new FinderRecommendReasonLoader(al2VarJ3);
        finderRecommendReasonLoader.f101759d = finderRecommendReasonLoader.f101759d;
        finderRecommendReasonLoader.f101760e = finderRecommendReasonLoader.f101760e;
        finderRecommendReasonLoader.setInitDone(new o0(this));
        finderRecommendReasonLoader.f101762g = new p0(this);
        this.f104306x = finderRecommendReasonLoader;
        MMActivity mMActivityD0 = d0();
        BaseFinderFeedLoader baseFinderFeedLoader = this.f104306x;
        if (baseFinderFeedLoader == null) {
            o.o("feedLoader");
            throw null;
        }
        this.f104303u = new vp(mMActivityD0, 2, 336, baseFinderFeedLoader);
        q0 q0Var = new q0(this, view, d0(), 336);
        this.f104304v = q0Var;
        l7 l7Var = (l7) ((n) q0Var.f101173u).getValue();
        if (l7Var != null) {
            l7Var.f361076f = 4;
        }
        wp wpVar = this.f104304v;
        if (wpVar == null) {
            o.o("viewCallback");
            throw null;
        }
        vp vpVar = this.f104303u;
        if (vpVar == null) {
            o.o("presenter");
            throw null;
        }
        wpVar.f101168p = vpVar;
        new g1(al2VarJ3, this.f104307y).j().s(new r0(view));
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        f104302z.clear();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() throws JSONException {
        ((gu) z.f207384a.b(this).a(gu.class)).E3(true);
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() throws JSONException {
        ((gu) z.f207384a.b(this).a(gu.class)).E3(false);
        super.onResume();
    }
}
