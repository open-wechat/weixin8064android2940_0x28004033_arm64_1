package v52;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.view.io;
import com.tencent.mm.ui.widget.RoundCornerFrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import qb2.nc;
import wq4.al2;

/* loaded from: classes3.dex */
public final class s1 extends io {

    /* renamed from: d, reason: collision with root package name */
    public final Fragment f378640d;

    /* renamed from: e, reason: collision with root package name */
    public final xd2.n f378641e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderLiveViewCallback f378642f;

    /* renamed from: g, reason: collision with root package name */
    public final al2 f378643g;

    /* renamed from: h, reason: collision with root package name */
    public long f378644h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f378645i;

    /* renamed from: m, reason: collision with root package name */
    public final String f378646m;

    /* renamed from: n, reason: collision with root package name */
    public final List f378647n;

    /* renamed from: o, reason: collision with root package name */
    public final Vector f378648o;

    public s1(Fragment fragment, xd2.n datas, boolean z16, FinderLiveViewCallback viewCallback, al2 al2Var, long j16, boolean z17) {
        kotlin.jvm.internal.o.g(datas, "datas");
        kotlin.jvm.internal.o.g(viewCallback, "viewCallback");
        this.f378640d = fragment;
        this.f378641e = datas;
        this.f378642f = viewCallback;
        this.f378643g = al2Var;
        this.f378644h = j16;
        this.f378645i = z17;
        this.f378646m = "Finder.FinderLiveViewCallback.Adapter";
        registerAdapterDataObserver(new m1(this));
        this.f378647n = new ArrayList();
        this.f378648o = new Vector();
    }

    public static final void v(s1 s1Var, Context context) {
        s1Var.getClass();
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = new FinderLiveVisitorPluginLayout(context, s1Var.f378640d, null, s1Var.f378643g);
        int i16 = xb5.s.f422307a;
        finderLiveVisitorPluginLayout.setUiState(1);
        s1Var.f378648o.add(new WeakReference(finderLiveVisitorPluginLayout));
        com.tencent.mm.sdk.platformtools.m2.j(s1Var.f378646m, "pluginLayout:" + finderLiveVisitorPluginLayout.hashCode() + " produced", null);
        synchronized (s1Var.f378647n) {
            ((ArrayList) s1Var.f378647n).add(finderLiveVisitorPluginLayout);
        }
    }

    public final void A(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null) {
                    childAt.animate().cancel();
                    if (childAt.hasTransientState()) {
                        com.tencent.mm.sdk.platformtools.m2.j("RecyclerViewAdapterEx", "[protectViewItemRecycleHealthy] child=" + childAt, null);
                    }
                    A(childAt);
                }
            }
            view.animate().cancel();
        }
    }

    public final void C(boolean z16, String from) {
        kotlin.jvm.internal.o.g(from, "from");
        RecyclerView.LayoutManager layoutManager = this.f378642f.f105652q.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "sidebar updateCorner " + z16 + ", from:" + from + ", first:" + iW + ", last:" + iY, null);
            if (iW < 0 || iY < 0) {
                return;
            }
            notifyItemRangeChanged(iW, (iY - iW) + 1, z16 ? "PayLoadCorner" : "PayLoadHideCorner");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f378641e.f422709e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Throwable {
        Object obj;
        xd2.n nVar;
        tb2.e eVar;
        n1 vh6 = (n1) h3Var;
        kotlin.jvm.internal.o.g(vh6, "vh");
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "onBindViewHolder start", null);
        xd2.m mVarY = y(i16);
        tb2.e eVarK0 = nc.f334681a.k0(mVarY);
        if (mVarY != null) {
            d9.e(d9.f96622a, "RV_VISITOR_" + mVarY.f422690d.f64540e, y8.f97211c.f97187b, null, false, false, false, 60, null);
        }
        View view = vh6.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        synchronized (this.f378647n) {
            if (((ArrayList) this.f378647n).isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "consumeView: item view list is empty, inflate visitor view", null);
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = new FinderLiveVisitorPluginLayout(context, this.f378640d, null, this.f378643g);
                finderLiveVisitorPluginLayout.setUiState(2);
                this.f378648o.add(new WeakReference(finderLiveVisitorPluginLayout));
                obj = finderLiveVisitorPluginLayout;
            } else {
                Object objRemove = ((ArrayList) this.f378647n).remove(((ArrayList) r10).size() - 1);
                ((FinderLiveVisitorPluginLayout) objRemove).setUiState(2);
                obj = objRemove;
            }
        }
        View view2 = (View) obj;
        view2.setId(R.id.f41374fq1);
        View viewFindViewById = viewGroup.findViewById(R.id.f41374fq1);
        if (viewFindViewById != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "pluginLayout:" + viewFindViewById.hashCode() + " replaced", null);
            viewGroup.removeView(viewFindViewById);
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout2 = viewFindViewById instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) viewFindViewById : null;
            if (finderLiveVisitorPluginLayout2 != null) {
                finderLiveVisitorPluginLayout2.setUiState(3);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "pluginLayout:" + view2.hashCode() + " addView", null);
        viewGroup.addView(view2, layoutParams);
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout3 = (FinderLiveVisitorPluginLayout) vh6.itemView.findViewById(R.id.f41374fq1);
        StringBuilder sb6 = new StringBuilder("bind view pos:");
        sb6.append(i16);
        sb6.append(", viewHolder:");
        sb6.append(vh6.hashCode());
        sb6.append(",pluginLayout:");
        sb6.append(finderLiveVisitorPluginLayout3.hashCode());
        sb6.append(',');
        sb6.append(mVarY != null ? mVarY.c() : null);
        sb6.append(", clickLiveId:");
        sb6.append(this.f378644h);
        sb6.append(", launchWithAnim:");
        sb6.append(this.f378645i);
        sb6.append(", buContext:");
        sb6.append((mVarY == null || (eVar = mVarY.f422691e) == null) ? null : Integer.valueOf(eVar.hashCode()));
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, string, null);
        aq2.b.f8722a.d(this.f378646m, string);
        if (mVarY == null || eVarK0 == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f378646m, "bind view err: data is null!!!", null);
        } else {
            finderLiveVisitorPluginLayout3.bindData(mVarY);
            View viewFindViewById2 = vh6.itemView.findViewById(R.id.f7s);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new q1(this, i16));
            }
            View viewFindViewById3 = vh6.itemView.findViewById(R.id.fjv);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener(new r1(this, i16));
            }
            if (this.f378644h == mVarY.f422690d.f64540e) {
                if (this.f378645i) {
                    finderLiveVisitorPluginLayout3.setAlpha(0.0f);
                } else {
                    finderLiveVisitorPluginLayout3.setAlpha(1.0f);
                }
                if (tb2.e.f363001m == null || (!((zd2.v0) r4.a(zd2.v0.class)).W4())) {
                    LiveConfig liveConfig = mVarY.f422690d;
                    finderLiveVisitorPluginLayout3.preloadLive(liveConfig.f64540e, liveConfig.f64548p, Integer.valueOf(liveConfig.f64549q), (8 & 8) != 0 ? false : false, (8 & 16) != 0 ? false : this.f378645i);
                    this.f378644h = 0L;
                }
                this.f378645i = false;
            }
            FinderLiveViewCallback finderLiveViewCallback = this.f378642f;
            if (((Boolean) ((oh5.n) finderLiveViewCallback.f105657v).getValue()).booleanValue()) {
                FinderLiveRecyclerView finderLiveRecyclerView = finderLiveViewCallback.f105652q;
                if (finderLiveRecyclerView.getScrollState() == 0) {
                    Integer numValueOf = (finderLiveViewCallback.f105646h == null || (nVar = nc.D) == null) ? null : Integer.valueOf(nVar.d());
                    if (numValueOf != null) {
                        numValueOf.intValue();
                        if (i16 != numValueOf.intValue()) {
                            finderLiveRecyclerView.post(new v3(finderLiveViewCallback, numValueOf, i16));
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveViewCallback", "bindCheckPrepareLive: current data is null", null);
                    }
                }
            }
            w(vh6, true);
            Context context2 = finderLiveVisitorPluginLayout3.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            x(finderLiveVisitorPluginLayout3, ((bd2.v) zVar.a((AppCompatActivity) context2).a(bd2.v.class)).f14521e);
            d9.e(d9.f96622a, "RV_VISITOR_" + mVarY.f422690d.f64540e, y8.f97212d.f97187b, null, false, false, false, 60, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "onBindViewHolder end", null);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup vg6, int i16) {
        kotlin.jvm.internal.o.g(vg6, "vg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "onCreateViewHolder type:" + i16, null);
        Context context = vg6.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ah0.v.V(new p1(this, false, context));
        Context context2 = vg6.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        RoundCornerFrameLayout roundCornerFrameLayout = new RoundCornerFrameLayout(context2);
        roundCornerFrameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return new n1(roundCornerFrameLayout);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(androidx.recyclerview.widget.h3 h3Var) {
        n1 holder = (n1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "onViewDetachedFromWindow, " + holder.hashCode(), null);
        super.onViewDetachedFromWindow(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        A(itemView);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(androidx.recyclerview.widget.h3 h3Var) {
        View viewFindViewById;
        n1 holder = (n1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        View view = holder.itemView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.f41374fq1)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "pluginLayout:" + viewFindViewById.hashCode() + " onViewRecycled", null);
        viewGroup.removeView(viewFindViewById);
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = viewFindViewById instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) viewFindViewById : null;
        if (finderLiveVisitorPluginLayout != null) {
            int i16 = xb5.s.f422307a;
            finderLiveVisitorPluginLayout.setUiState(3);
        }
    }

    public final void w(n1 n1Var, boolean z16) {
        View view = n1Var.itemView;
        RoundCornerFrameLayout roundCornerFrameLayout = view instanceof RoundCornerFrameLayout ? (RoundCornerFrameLayout) view : null;
        if (roundCornerFrameLayout != null) {
            if (z16) {
                roundCornerFrameLayout.setRadius(roundCornerFrameLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.f36550dv));
            } else {
                roundCornerFrameLayout.setRadius(0.0f);
            }
        }
    }

    public final void x(FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout, boolean z16) {
        if (finderLiveVisitorPluginLayout != null) {
            float dimension = finderLiveVisitorPluginLayout.getContext().getResources().getDimension(R.dimen.f36530db);
            float dimension2 = finderLiveVisitorPluginLayout.getContext().getResources().getDimension(R.dimen.f36462bl);
            View viewFindViewById = finderLiveVisitorPluginLayout.findViewById(R.id.fqc);
            int i16 = z16 ? (int) dimension2 : (int) dimension;
            ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 == null) {
                    return;
                }
                layoutParams3.topMargin = i16;
                return;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams4 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                ConstraintLayout.LayoutParams layoutParams5 = layoutParams4 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams4 : null;
                if (layoutParams5 == null) {
                    return;
                }
                layoutParams5.f6585u = i16;
            }
        }
    }

    public final xd2.m y(int i16) {
        if (i16 >= 0 && i16 < getItemCount()) {
            return (xd2.m) this.f378641e.f422709e.get(i16);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f378646m, "getData invalid pos:" + i16 + '!', null);
        return null;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        n1 holder = (n1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        boolean zContains = payloads.contains("PayLoadCorner");
        String str = this.f378646m;
        boolean z16 = false;
        boolean z17 = true;
        if (zContains) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "sidebar updateCorner show, position:" + i16, null);
            w(holder, true);
            z17 = false;
        }
        if (payloads.contains("PayLoadHideCorner")) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "sidebar updateCorner hide, position:" + i16, null);
            w(holder, false);
        } else {
            z16 = z17;
        }
        if (z16) {
            super.onBindViewHolder(holder, i16, payloads);
        }
    }
}
