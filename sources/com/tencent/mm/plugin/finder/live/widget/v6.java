package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class v6 extends d0 implements View.OnClickListener {
    public final tb2.e H;
    public final k72.f I;

    /* renamed from: J, reason: collision with root package name */
    public final String f113394J;
    public final int K;
    public final int L;
    public View M;
    public FrameLayout N;
    public MMSwitchBtn P;
    public TextView Q;
    public TextView R;
    public LinearLayout S;
    public View T;
    public View U;
    public View V;
    public View W;
    public View X;
    public ConstraintLayout Y;
    public TextView Z;

    /* renamed from: l1, reason: collision with root package name */
    public View f113395l1;

    /* renamed from: p0, reason: collision with root package name */
    public FrameLayout f113396p0;

    /* renamed from: p1, reason: collision with root package name */
    public WxRecyclerView f113397p1;

    /* renamed from: q1, reason: collision with root package name */
    public x6 f113398q1;

    /* renamed from: r1, reason: collision with root package name */
    public final u7 f113399r1;

    /* renamed from: s1, reason: collision with root package name */
    public final p7 f113400s1;

    /* renamed from: t1, reason: collision with root package name */
    public final o55.r f113401t1;

    /* renamed from: u1, reason: collision with root package name */
    public final int[] f113402u1;

    /* renamed from: x0, reason: collision with root package name */
    public ConstraintLayout f113403x0;

    /* renamed from: y0, reason: collision with root package name */
    public ProgressBar f113404y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(Context context, tb2.e liveData, k72.f controller) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.H = liveData;
        this.I = controller;
        this.f113394J = "FinderLiveAnchorMusicSingSongViewCallback";
        this.K = 1;
        this.L = 2;
        this.f113399r1 = controller.f286762n;
        this.f113400s1 = controller.f286763o;
        this.f113401t1 = new o55.r(context);
        this.f113402u1 = new int[2];
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        FrameLayout frameLayout;
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f113394J, "initView", null);
        this.M = rootView.findViewById(R.id.emw);
        this.N = (FrameLayout) rootView.findViewById(R.id.if7);
        this.P = (MMSwitchBtn) rootView.findViewById(R.id.f42043if5);
        this.Q = (TextView) rootView.findViewById(R.id.if6);
        Q();
        this.R = (TextView) rootView.findViewById(R.id.emp);
        this.S = (LinearLayout) rootView.findViewById(R.id.emq);
        TextView textView = this.R;
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        this.f113396p0 = (FrameLayout) rootView.findViewById(R.id.mxx);
        this.f113403x0 = (ConstraintLayout) rootView.findViewById(R.id.mxv);
        this.f113404y0 = (ProgressBar) rootView.findViewById(R.id.mxy);
        rootView.setOnClickListener(this);
        this.T = rootView.findViewById(R.id.emo);
        View viewFindViewById = rootView.findViewById(R.id.fm6);
        this.U = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        this.V = rootView.findViewById(R.id.f43160mx2);
        View viewFindViewById2 = rootView.findViewById(R.id.jg_);
        this.W = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this);
        }
        View viewFindViewById3 = rootView.findViewById(R.id.f39425l9);
        this.X = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this);
        }
        this.Y = (ConstraintLayout) rootView.findViewById(R.id.mxn);
        TextView textView2 = (TextView) rootView.findViewById(R.id.mxk);
        this.Z = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        this.f113395l1 = rootView.findViewById(R.id.mx9);
        View viewFindViewById4 = rootView.findViewById(R.id.emo);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f113398q1 = new x6((ViewGroup) viewFindViewById4, d6.f111536d);
        WxRecyclerView wxRecyclerView = this.f113397p1;
        androidx.recyclerview.widget.c2 adapter = wxRecyclerView != null ? wxRecyclerView.getAdapter() : null;
        od2.o1 o1Var = adapter instanceof od2.o1 ? (od2.o1) adapter : null;
        if (((o1Var == null || (arrayList = o1Var.f318422h) == null) ? 0 : arrayList.size()) >= 10) {
            ConstraintLayout constraintLayout = this.f113403x0;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
        } else {
            ConstraintLayout constraintLayout2 = this.f113403x0;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
        }
        TextView textView3 = this.Q;
        if (textView3 != null) {
            textView3.setOnClickListener(new g6(this, rootView));
        }
        x6 x6Var = this.f113398q1;
        WxRecyclerView wxRecyclerView2 = x6Var != null ? x6Var.f113621a : null;
        this.f113397p1 = wxRecyclerView2;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.P(new h6(this));
        }
        if (!((zd2.v0) this.H.a(zd2.v0.class)).W4() && (frameLayout = this.f113396p0) != null) {
            frameLayout.setVisibility(8);
        }
        od2.o1 o1Var2 = this.I.f286761m;
        if (o1Var2 != null) {
            o1Var2.f318425n = new i6(this, o1Var2);
            o1Var2.f318423i = new j6(this, o1Var2);
            o1Var2.f318424m = new k6(this);
            o1Var2.f318426o = new l6(this);
        }
        WxRecyclerView wxRecyclerView3 = this.f113397p1;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.setAdapter(o1Var2);
            wxRecyclerView3.setLayoutManager(new LinearLayoutManager(wxRecyclerView3.getContext()));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean B() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return true;
    }

    public final void Q() {
        MMSwitchBtn mMSwitchBtn = this.P;
        tb2.e eVar = this.H;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(md2.k4.f304092a.h2(eVar));
        }
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zH2 = k4Var.h2(eVar);
        od2.o1 o1Var = this.I.f286761m;
        if (o1Var != null) {
            o1Var.y(zH2);
        }
        ((zd2.e6) eVar.a(zd2.e6.class)).f443754i.postValue(Boolean.valueOf(k4Var.h2(eVar)));
    }

    public final void R(boolean z16) throws Resources.NotFoundException {
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        if (z16) {
            d0.J(this, null, false, 0, 7, null);
        }
        View view = this.V;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FrameLayout frameLayout = this.N;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.Y;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        LinearLayout linearLayout = this.S;
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
        }
        View view2 = this.f113395l1;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ProgressBar progressBar = this.f113404y0;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        Context context = this.f111497e;
        if (context.getResources().getConfiguration().orientation != 2 || (textView = this.Z) == null) {
            return;
        }
        if (textView == null || (layoutParams = textView.getLayoutParams()) == null) {
            layoutParams = null;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, is4.a.f(context, R.dimen.f36530db));
        }
        textView.setLayoutParams(layoutParams);
    }

    public final void S(List musicData) throws Resources.NotFoundException {
        ViewTreeObserver viewTreeObserver;
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(musicData, "musicData");
        d0.J(this, null, false, 0, 7, null);
        int size = musicData.size();
        com.tencent.mm.sdk.platformtools.m2.j(this.f113394J, "showMusicView size:" + size, null);
        TextView textView = this.R;
        if (textView != null) {
            Context context = this.f111497e;
            textView.setText(size > 0 ? context.getResources().getString(R.string.eiu, String.valueOf(size)) : context.getResources().getString(R.string.eiu, "-"));
        }
        Q();
        View view = this.V;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ConstraintLayout constraintLayout = this.Y;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        View view2 = this.f113395l1;
        if (view2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "showMusicView", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FrameLayout frameLayout = this.N;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        WxRecyclerView wxRecyclerView = this.f113397p1;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(0);
        }
        LinearLayout linearLayout = this.S;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ProgressBar progressBar = this.f113404y0;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        WxRecyclerView wxRecyclerView2 = this.f113397p1;
        Object adapter = wxRecyclerView2 != null ? wxRecyclerView2.getAdapter() : null;
        od2.o1 o1Var = adapter instanceof od2.o1 ? (od2.o1) adapter : null;
        if (((o1Var == null || (arrayList = o1Var.f318422h) == null) ? 0 : arrayList.size()) >= 10) {
            ConstraintLayout constraintLayout2 = this.f113403x0;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
        } else {
            ConstraintLayout constraintLayout3 = this.f113403x0;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
        }
        WxRecyclerView wxRecyclerView3 = this.f113397p1;
        if (wxRecyclerView3 == null || (viewTreeObserver = wxRecyclerView3.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new s6(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void g(boolean z16) {
        IBinder windowToken;
        super.g(z16);
        View view = this.T;
        if (view == null || (windowToken = view.getWindowToken()) == null) {
            return;
        }
        Object systemService = this.f111497e.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.anb;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        u7 u7Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.fm6) {
            d0.h(this, false, 1, null);
        } else {
            p7 p7Var = this.f113400s1;
            if (numValueOf != null && numValueOf.intValue() == R.id.mxk) {
                tb2.e eVar = this.H;
                boolean zW4 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
                k72.f fVar = this.I;
                if (zW4) {
                    fVar.Q3(true);
                    fVar.O3(true, new r6(this));
                } else {
                    if (p7Var != null) {
                        d0.J(p7Var, this, false, 0, 6, null);
                    }
                    MMSwitchBtn mMSwitchBtn = this.P;
                    if (mMSwitchBtn != null) {
                        mMSwitchBtn.setCheck(true);
                    }
                    ((zd2.e6) eVar.a(zd2.e6.class)).f443754i.postValue(Boolean.TRUE);
                    fVar.Q3(true);
                }
            } else if (numValueOf != null && numValueOf.intValue() == R.id.f39425l9) {
                if (p7Var != null) {
                    d0.J(p7Var, this, false, 0, 6, null);
                }
            } else if (numValueOf != null && numValueOf.intValue() == R.id.jg_ && (u7Var = this.f113399r1) != null) {
                d0.J(u7Var, this, false, 0, 6, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
