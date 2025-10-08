package no2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bd2.a;
import bd2.q;
import bd2.w;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.view.sidebar.DraggableConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.qg;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import fe2.l5;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.d;
import s65.a1;
import v52.g4;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a */
    public final String f313013a;

    /* renamed from: b */
    public final Context f313014b;

    /* renamed from: c */
    public final ConstraintLayout f313015c;

    /* renamed from: d */
    public final ConstraintLayout f313016d;

    /* renamed from: e */
    public final DraggableConstraintLayout f313017e;

    /* renamed from: f */
    public final ConstraintLayout f313018f;

    /* renamed from: g */
    public final d f313019g;

    /* renamed from: h */
    public final ViewGroup f313020h;

    /* renamed from: i */
    public int f313021i;

    /* renamed from: j */
    public int f313022j;

    /* renamed from: k */
    public int f313023k;

    /* renamed from: l */
    public int f313024l;

    /* renamed from: m */
    public int f313025m;

    /* renamed from: n */
    public float f313026n;

    public l(d config, ViewGroup parent, int i16, int i17) {
        o.g(config, "config");
        o.g(parent, "parent");
        this.f313013a = "Finder.FinderSideBar";
        int i18 = DraggableConstraintLayout.L;
        this.f313021i = 0;
        this.f313019g = config;
        this.f313020h = parent;
        Context context = parent.getContext();
        o.f(context, "getContext(...)");
        this.f313014b = context;
        View viewInflate = LayoutInflater.from(context).inflate(i16, parent, false);
        o.e(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        if (i17 >= 0) {
            parent.addView(constraintLayout, i17, new ViewGroup.LayoutParams(-1, -1));
        } else {
            parent.addView(constraintLayout, new ViewGroup.LayoutParams(-1, -1));
        }
        View viewFindViewById = constraintLayout.findViewById(R.id.mwc);
        o.f(viewFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById;
        this.f313015c = constraintLayout2;
        View viewFindViewById2 = constraintLayout.findViewById(R.id.mwb);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f313016d = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = constraintLayout.findViewById(R.id.mw9);
        o.f(viewFindViewById3, "findViewById(...)");
        DraggableConstraintLayout draggableConstraintLayout = (DraggableConstraintLayout) viewFindViewById3;
        this.f313017e = draggableConstraintLayout;
        View viewFindViewById4 = constraintLayout.findViewById(R.id.mw_);
        o.f(viewFindViewById4, "findViewById(...)");
        ConstraintLayout constraintLayout3 = (ConstraintLayout) viewFindViewById4;
        this.f313018f = constraintLayout3;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams((int) ((qg.a(context).f196354a * 0.14f) + is4.a.b(context, 24)), 0);
        layoutParams.f6580p = R.id.mw9;
        layoutParams.f6570i = R.id.mwc;
        layoutParams.f6572j = R.id.mwb;
        layoutParams.M = 0;
        layoutParams.K = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
        constraintLayout3.setLayoutParams(layoutParams);
        bd2.j jVar = (bd2.j) config;
        ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
        o.e(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).height = is4.a.b(constraintLayout2.getContext(), 64) + nk.h(constraintLayout2.getContext());
        jVar.f14474b = (TextView) constraintLayout2.findViewById(R.id.i8g);
        jVar.f14475c = (ImageView) constraintLayout2.findViewById(R.id.ihk);
        TextView textView = jVar.f14474b;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        q qVar = jVar.f14481i;
        ViewParent parent2 = qVar.f14487a.getParent();
        o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = qVar.f14487a;
        ((ViewGroup) parent2).removeView(view);
        draggableConstraintLayout.addView(view, 0, new ConstraintLayout.LayoutParams(-1, -1));
        jVar.f14480h = draggableConstraintLayout;
        View viewFindViewById5 = draggableConstraintLayout.findViewById(R.id.ih1);
        jVar.f14478f = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new bd2.b(qVar));
        }
        jVar.f14476d = constraintLayout3.findViewById(R.id.mw5);
        jVar.f14477e = constraintLayout3.findViewById(R.id.mw4);
        View view2 = jVar.f14476d;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig", "hideSideBarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig", "hideSideBarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = jVar.f14477e;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig", "hideSideBarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/sidebar/FinderLiveSideBar$FinderLiveSideBarConfig", "hideSideBarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById6 = constraintLayout3.findViewById(R.id.i_n);
        o.f(viewFindViewById6, "findViewById(...)");
        qVar.f14493g = (WxRecyclerView) viewFindViewById6;
        WxRecyclerView wxRecyclerViewC = qVar.c();
        Context context2 = constraintLayout3.getContext();
        o.f(context2, "getContext(...)");
        wxRecyclerViewC.setLayoutManager(new FinderLinearLayoutManager(context2));
        WxRecyclerView wxRecyclerViewC2 = qVar.c();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.live.sidebar.FinderLiveSideBar$FinderLiveSideBarConfig$buildSideBar$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == a.class.hashCode()) {
                    return new w();
                }
                o.d(null);
                throw new d();
            }
        }, qVar.f14495i, true);
        wxRecyclerAdapter.f20416o = new bd2.c(qVar);
        wxRecyclerAdapter.E = new bd2.e(jVar, qVar);
        wxRecyclerViewC2.setAdapter(wxRecyclerAdapter);
        qVar.c().N(new bd2.f(qVar));
        a1.g(qVar.c(), new bd2.g(qVar));
        qVar.c().f(new bd2.h(qVar));
        draggableConstraintLayout.setDragListener(new b(this));
        parent.post(new c(this));
    }

    public static final void a(l lVar) {
        int i16;
        DraggableConstraintLayout draggableConstraintLayout = lVar.f313017e;
        int iAbs = Math.abs(draggableConstraintLayout.getWidth() - lVar.f313023k);
        int iAbs2 = Math.abs((draggableConstraintLayout.getWidth() - lVar.f313023k) - lVar.f313022j);
        m2.j(lVar.f313013a, "determineDragMode distanceFromTarget:" + iAbs + ", " + iAbs2 + ", bodyRoot.width:" + draggableConstraintLayout.getWidth() + ", targetBodyWidth:" + lVar.f313023k + ", totalDistance:" + lVar.f313022j, null);
        if (iAbs > iAbs2) {
            int i17 = DraggableConstraintLayout.L;
            i16 = 1;
        } else {
            int i18 = DraggableConstraintLayout.L;
            i16 = 2;
        }
        lVar.f313021i = i16;
        boolean z16 = i16 == 1;
        int i19 = lVar.f313022j;
        draggableConstraintLayout.F(z16, i19 / 2, i19);
    }

    public final void b(float f16) {
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout;
        l5 startUIC;
        m2.j(this.f313013a, "dragging percent:" + f16, null);
        if (f16 == this.f313026n) {
            return;
        }
        int i16 = this.f313021i;
        int i17 = DraggableConstraintLayout.L;
        float f17 = i16 == 1 ? f16 : 1.0f - f16;
        DraggableConstraintLayout draggableConstraintLayout = this.f313017e;
        ViewGroup.LayoutParams layoutParams = draggableConstraintLayout.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) ((this.f313022j * (1.0f - f17)) + this.f313023k);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) (this.f313024l * f17);
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) (this.f313025m * f17);
        draggableConstraintLayout.requestLayout();
        bd2.j jVar = (bd2.j) this.f313019g;
        TextView textView = jVar.f14474b;
        if (textView != null) {
            textView.setAlpha(f17);
        }
        View view = jVar.f14480h;
        ViewGroup.LayoutParams layoutParams3 = view != null ? view.getLayoutParams() : null;
        ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
        View view2 = jVar.f14480h;
        Object parent = view2 != null ? view2.getParent() : null;
        View view3 = parent instanceof View ? (View) parent : null;
        Integer numValueOf = view3 != null ? Integer.valueOf(view3.getHeight()) : null;
        int i18 = layoutParams4 != null ? ((ViewGroup.MarginLayoutParams) layoutParams4).width : 0;
        int iIntValue = (numValueOf == null || layoutParams4 == null) ? 0 : (numValueOf.intValue() - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
        bd2.k kVar = jVar.f14481i.f14492f;
        if (kVar != null) {
            g4 g4Var = (g4) kVar;
            m2.j("Finder.FinderLiveViewCallback", "sidebar onDragProgress percent:" + f17 + ", width:" + i18 + ", height:" + iIntValue, null);
            FinderLiveViewCallback finderLiveViewCallback = g4Var.f378486c;
            if (i18 > 0 && iIntValue > 0 && (finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e) != null && (startUIC = finderLiveVisitorPluginLayout.getStartUIC()) != null) {
                l5.o(startUIC, new oh5.l(Integer.valueOf(i18), Integer.valueOf(iIntValue)), false, 2, null);
            }
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout2 = finderLiveViewCallback.f105655t.f378679e;
            View viewFindViewById = finderLiveVisitorPluginLayout2 != null ? finderLiveVisitorPluginLayout2.findViewById(R.id.fqc) : null;
            float f18 = g4Var.f378485b;
            float f19 = g4Var.f378484a;
            int i19 = (int) (((f18 - f19) * f17) + f19);
            ViewGroup.LayoutParams layoutParams5 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
            if (layoutParams5 instanceof RelativeLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams6 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams7 = layoutParams6 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams6 : null;
                if (layoutParams7 != null) {
                    layoutParams7.topMargin = i19;
                }
            } else if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                Object layoutParams8 = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                ConstraintLayout.LayoutParams layoutParams9 = layoutParams8 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams8 : null;
                if (layoutParams9 != null) {
                    layoutParams9.f6585u = i19;
                }
                if (viewFindViewById != null) {
                    viewFindViewById.requestLayout();
                }
            }
            RecyclerView.LayoutManager layoutManager = finderLiveViewCallback.f105652q.getLayoutManager();
            o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int i26 = finderLiveViewCallback.f105655t.f378680f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(i26));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$3", "onDragProgress", "(FII)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/live/FinderLiveViewCallback$initView$3", "onDragProgress", "(FII)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        this.f313026n = f16;
    }

    public final void c(boolean z16) {
        int i16;
        m2.j(this.f313013a, "innerEnableDrag showing:" + z16, null);
        if (z16) {
            int i17 = DraggableConstraintLayout.L;
            i16 = 2;
        } else {
            int i18 = DraggableConstraintLayout.L;
            i16 = 1;
        }
        this.f313021i = i16;
        int i19 = this.f313022j;
        this.f313017e.F(!z16, i19 / 2, i19);
    }

    public final void d(View view, float f16, float f17, long j16, di5.a aVar) {
        k kVar = new k(this, f16, f17);
        kVar.setDuration((long) (j16 * Math.abs(f17 - f16)));
        kVar.setAnimationListener(new j(aVar));
        kVar.setInterpolator(new LinearInterpolator());
        view.startAnimation(kVar);
    }
}
