package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class l1 extends UIComponent {

    /* renamed from: d */
    public RecyclerView f126957d;

    /* renamed from: e */
    public final oh5.g f126958e;

    /* renamed from: f */
    public final oh5.g f126959f;

    /* renamed from: g */
    public final com.tencent.mm.sdk.platformtools.q3 f126960g;

    /* renamed from: h */
    public sf2.y1 f126961h;

    /* renamed from: i */
    public com.tencent.mm.plugin.finder.convert.pf f126962i;

    /* renamed from: m */
    public c75.s0 f126963m;

    /* renamed from: n */
    public a f126964n;

    /* renamed from: o */
    public final int[] f126965o;

    /* renamed from: p */
    public int f126966p;

    /* renamed from: q */
    public int f126967q;

    /* renamed from: r */
    public final oh5.g f126968r;

    /* renamed from: s */
    public c1 f126969s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126958e = oh5.h.a(new e1(this));
        this.f126959f = oh5.h.a(new d1(this));
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f126960g = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f126965o = new int[2];
        this.f126968r = oh5.h.a(new h1(this));
    }

    public static void F3(l1 l1Var, boolean z16, CharSequence charSequence, long j16, Drawable drawable, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            j16 = 3000;
        }
        if ((i16 & 8) != 0) {
            drawable = null;
        }
        l1Var.getClass();
        c1 c1Var = new c1(0);
        c1Var.f125924a = charSequence;
        c1Var.f125925b = j16;
        RecyclerView recyclerView = l1Var.f126957d;
        Object layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        c1Var.f125927d = linearLayoutManager != null ? linearLayoutManager.w() : -1;
        c1Var.f125928e = System.currentTimeMillis();
        if (drawable != null) {
            c1Var.f125926c = drawable;
        }
        l1Var.I3(z16, c1Var);
    }

    public final ViewGroup B3() {
        return (ViewGroup) this.f126959f.getValue();
    }

    public final void C3(boolean z16, c1 c1Var) {
        c1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DoubleClickTipUIC", "[hideCompleted] isBegin=" + z16 + " action=0", null);
    }

    public final boolean D3() {
        c75.s0 s0Var = this.f126963m;
        sf2.y1 y1Var = this.f126961h;
        if (s0Var != null && y1Var != null) {
            com.tencent.mm.plugin.finder.convert.pf pfVar = this.f126962i;
            if (pfVar != null) {
                pfVar.h(s0Var, y1Var, 0, 2019, false, null);
            }
            return this.f126962i != null;
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.DoubleClickTipUIC", "notifyHeaderFullMergedView fail,feedFullMergedHeaderHolder:" + this.f126963m + ",headerFullMergedData:" + this.f126961h, null);
        return false;
    }

    public final void E3(RecyclerView recyclerView, sf2.y1 headerFullMergedData, com.tencent.mm.plugin.finder.feed.yx presenter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(headerFullMergedData, "headerFullMergedData");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f126961h = headerFullMergedData;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.eb);
        viewGroup.setVisibility(0);
        this.f126962i = new com.tencent.mm.plugin.finder.convert.pf(presenter);
        LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(getContext());
        kotlin.jvm.internal.o.d(this.f126962i);
        View viewInflate = layoutInflaterB.inflate(R.layout.h, viewGroup, false);
        viewGroup.addView(viewInflate);
        c75.s0 s0Var = new c75.s0(viewInflate);
        s0Var.f20436m = recyclerView;
        this.f126963m = s0Var;
        s0Var.f20435i = headerFullMergedData;
        com.tencent.mm.plugin.finder.convert.pf pfVar = this.f126962i;
        if (pfVar != null) {
            pfVar.i(recyclerView, s0Var, 2019);
            pfVar.h(s0Var, headerFullMergedData, 0, 2019, false, null);
        }
    }

    public final void G3(boolean z16, c1 c1Var) {
        c1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DoubleClickTipUIC", "[showCompleted] isBegin=" + z16 + " action=0", null);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f126960g;
        TextView textView = (TextView) findViewById(R.id.oa_);
        if (textView != null) {
            textView.setText(c1Var.f125924a);
            textView.setVisibility(0);
        }
        WeImageView weImageView = (WeImageView) findViewById(R.id.oaf);
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        q3Var.postDelayed(new i1(this, c1Var), c1Var.f125925b);
    }

    public final void I3(boolean z16, c1 c1Var) {
        View viewFindViewById;
        boolean z17 = false;
        if (!z16) {
            c1 c1Var2 = this.f126969s;
            if (c1Var2 != null) {
                c1Var.getClass();
                z17 = true;
            }
            if ((z17 || c1Var2 == null) && (viewFindViewById = findViewById(R.id.ed)) != null) {
                viewFindViewById.animate().cancel();
                if (viewFindViewById.getVisibility() == 0) {
                    C3(true, c1Var);
                    viewFindViewById.animate().alpha(0.0f).setDuration(300L).setListener(new k1(viewFindViewById, this, c1Var)).start();
                    return;
                }
                return;
            }
            return;
        }
        this.f126969s = c1Var;
        View viewFindViewById2 = findViewById(R.id.ed);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackground(c1Var.f125926c);
            viewFindViewById2.animate().cancel();
            G3(true, c1Var);
            if (viewFindViewById2.getVisibility() == 8) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC", "showTips", "(ZLcom/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$Action;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC", "showTips", "(ZLcom/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$Action;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC", "showTips", "(ZLcom/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$Action;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC", "showTips", "(ZLcom/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$Action;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById2.animate().alpha(1.0f).setDuration(300L).setListener(new j1(this, c1Var)).start();
            }
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((x90) d05.z.f207384a.a(activity).a(x90.class)).C3();
    }

    public final void J3() {
        ViewTreeObserver viewTreeObserver;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DoubleClickTipUIC", "unRegisteActionBarLayoutChangeListener!", null);
        ViewGroup viewGroupB3 = B3();
        if (viewGroupB3 != null && (viewTreeObserver = viewGroupB3.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) ((oh5.n) this.f126968r).getValue());
        }
        this.f126964n = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        RecyclerView recyclerView = (RecyclerView) getRootView().findViewById(R.id.o8_);
        this.f126957d = recyclerView;
        if (recyclerView != null) {
            recyclerView.f(new f1(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f126960g.removeCallbacksAndMessages(null);
        J3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126958e = oh5.h.a(new e1(this));
        this.f126959f = oh5.h.a(new d1(this));
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f126960g = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f126965o = new int[2];
        this.f126968r = oh5.h.a(new h1(this));
    }
}
