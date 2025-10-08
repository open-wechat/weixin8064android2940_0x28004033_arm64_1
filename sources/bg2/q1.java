package bg2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveItemConvertFactory;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.List;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public abstract class q1 implements d {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f15596d;

    /* renamed from: e, reason: collision with root package name */
    public final AbsNearByFragment f15597e;

    /* renamed from: f, reason: collision with root package name */
    public final c f15598f;

    /* renamed from: g, reason: collision with root package name */
    public final View f15599g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f15600h;

    /* renamed from: i, reason: collision with root package name */
    public final i52 f15601i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f15602m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f15603n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f15604o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f15605p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f15606q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f15607r;

    /* renamed from: s, reason: collision with root package name */
    public final yc2.d f15608s;

    /* renamed from: t, reason: collision with root package name */
    public WxRecyclerAdapter f15609t;

    /* renamed from: u, reason: collision with root package name */
    public final u1 f15610u;

    /* renamed from: v, reason: collision with root package name */
    public NearbyLiveItemConvertFactory f15611v;

    /* renamed from: w, reason: collision with root package name */
    public final p1 f15612w;

    public q1(MMActivity baseContext, AbsNearByFragment absNearByFragment, c presenter, View parent, boolean z16, i52 i52Var) {
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f15596d = baseContext;
        this.f15597e = absNearByFragment;
        this.f15598f = presenter;
        this.f15599g = parent;
        this.f15600h = z16;
        this.f15601i = i52Var;
        m2.j("NearbyLiveViewCallback", "#init", null);
        this.f15602m = oh5.h.a(new k1(this));
        this.f15603n = oh5.h.a(new j1(this));
        this.f15604o = oh5.h.a(new b1(this));
        oh5.h.a(new l1(this));
        this.f15605p = oh5.h.a(new m1(this));
        this.f15606q = oh5.h.a(new n1(this));
        this.f15607r = oh5.h.a(new o1(this));
        this.f15608s = new yc2.d();
        this.f15610u = new u1(baseContext, absNearByFragment, presenter.getCommentScene(), presenter);
        this.f15612w = new p1(this, g());
    }

    public final al2 a() {
        AbsNearByFragment absNearByFragment = this.f15597e;
        if (absNearByFragment != null) {
            return ((jz) d05.z.f207384a.b(absNearByFragment).a(jz.class)).J3();
        }
        MMActivity activity = this.f15596d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
    }

    public final WxRecyclerView e() {
        return (WxRecyclerView) ((oh5.n) this.f15603n).getValue();
    }

    public WxRefreshLayout f() {
        FinderRefreshLayout finderRefreshLayoutG = g();
        kotlin.jvm.internal.o.f(finderRefreshLayoutG, "<get-rlLayout>(...)");
        return finderRefreshLayoutG;
    }

    public final FinderRefreshLayout g() {
        return (FinderRefreshLayout) this.f15602m.getValue();
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f15596d;
    }

    public final RecyclerView j() {
        return (RecyclerView) ((oh5.n) this.f15607r).getValue();
    }

    public final int l() {
        i52 i52Var;
        AbsNearByFragment absNearByFragment = this.f15597e;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = absNearByFragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) absNearByFragment : null;
        if (nearbyLiveSquareTabFragment == null || (i52Var = nearbyLiveSquareTabFragment.f114605s) == null) {
            return 0;
        }
        return i52Var.getInteger(0);
    }

    public void o(List cacheData) {
        List data;
        kotlin.jvm.internal.o.g(cacheData, "cacheData");
        WxRecyclerAdapter wxRecyclerAdapter = this.f15609t;
        if (wxRecyclerAdapter != null && (data = wxRecyclerAdapter.getData()) != null) {
            data.clear();
            data.addAll(cacheData);
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f15609t;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
    }
}
