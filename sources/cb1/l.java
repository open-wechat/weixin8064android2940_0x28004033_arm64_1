package cb1;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarPlaceHolderView;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class l extends nb1.c implements rd1.g, View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final p5 f21587d;

    /* renamed from: e, reason: collision with root package name */
    public int f21588e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f21589f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f21590g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21591h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v f21592i;

    public l(v vVar, p5 page) {
        kotlin.jvm.internal.o.g(page, "page");
        this.f21592i = vVar;
        this.f21587d = page;
        this.f21588e = -1;
        this.f21590g = oh5.h.a(new k(this));
        page.f(new j(vVar, this));
        page.H.setCapsuleBarInteractionDelegate(this);
    }

    @Override // rd1.g
    public void d(View.OnClickListener onClickListener) {
        this.f21589f = onClickListener;
        if (this.f21591h) {
            i iVar = this.f21592i.f21685c;
            if (iVar != null) {
                iVar.setHomeButtonOnClickListener(onClickListener);
            } else {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
        }
    }

    @Override // rd1.i0
    public boolean e(boolean z16, rd1.h0 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return ((o) this.f21592i.f21689g.getValue()).e(z16, reason);
    }

    @Override // rd1.g
    public void f(View.OnClickListener onClickListener) {
        oh5.g gVar = this.f21590g;
        j2 j2Var = (j2) ((oh5.n) gVar).getValue();
        j2Var.f21576d = onClickListener;
        AppBrandRuntime runtime = this.f21587d.getRuntime();
        kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
        j2Var.f21577e = runtime;
        if (this.f21591h) {
            i iVar = this.f21592i.f21685c;
            if (iVar != null) {
                iVar.setOptionButtonOnClickListener((j2) ((oh5.n) gVar).getValue());
            } else {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
        }
    }

    @Override // rd1.g
    public void k(int i16) {
        this.f21588e = i16;
        if (this.f21591h) {
            i iVar = this.f21592i.f21685c;
            if (iVar != null) {
                iVar.setStyleColor(i16);
            } else {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
        }
    }

    @Override // rd1.g
    public void n(int i16) {
        q();
    }

    @Override // nb1.c
    public void o() {
        v vVar = this.f21592i;
        u0 u0Var = vVar.f21691i;
        if (u0Var == null) {
            kotlin.jvm.internal.o.o("blinkWrapper");
            throw null;
        }
        Animator animator = u0Var.f21680f;
        if (animator != null) {
            animator.pause();
        }
        vVar.c().setVisibility(4);
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandCapsuleBarManager", "onEnterFullscreen", null);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (this.f21591h) {
            if (i16 == i26 && i17 == i27 && i18 == i28 && i19 == i29) {
                return;
            }
            q();
        }
    }

    @Override // nb1.c
    public void p() {
        v vVar = this.f21592i;
        u0 u0Var = vVar.f21691i;
        if (u0Var == null) {
            kotlin.jvm.internal.o.o("blinkWrapper");
            throw null;
        }
        Animator animator = u0Var.f21680f;
        if (animator != null) {
            animator.resume();
        }
        vVar.c().setVisibility(0);
        com.tencent.mm.sdk.platformtools.m2.j("AppBrandCapsuleBarManager", "onExitFullscreen", null);
    }

    public final void q() {
        int visibility;
        ViewGroup.LayoutParams layoutParams;
        v vVar = this.f21592i;
        i iVar = vVar.f21685c;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("capsuleBarView");
            throw null;
        }
        boolean zIsLaidOut = iVar.getCapsuleContentAreaView().isLaidOut();
        p5 p5Var = this.f21587d;
        if (zIsLaidOut) {
            p5Var.H.getCapsuleView().setFixedWidth(iVar.getCapsuleContentAreaView().getMeasuredWidth());
            p5Var.H.getCapsuleView().setFixedHeight(iVar.getCapsuleContentAreaView().getMeasuredHeight());
        }
        AppBrandCapsuleBarPlaceHolderView capsuleView = p5Var.H.getCapsuleView();
        if (capsuleView != null && (layoutParams = capsuleView.getLayoutParams()) != null) {
            View capsuleContentAreaView = iVar.getCapsuleContentAreaView();
            vVar.getClass();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? new FrameLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = 21;
            layoutParams2.width = -2;
            capsuleContentAreaView.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = p5Var.H.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i16 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = iVar.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
        layoutParams5.topMargin = i16;
        layoutParams5.gravity = 5;
        ViewGroup.LayoutParams layoutParams6 = iVar.getLayoutParams();
        if (layoutParams6 != null && layoutParams6.height != p5Var.H.getMeasuredHeight()) {
            rd1.b bVar = p5Var.H;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.c(bVar)) {
                layoutParams6.height = p5Var.H.getMeasuredHeight();
            }
        }
        iVar.requestLayout();
        AppBrandCapsuleBarPlaceHolderView capsuleView2 = p5Var.H.getCapsuleView();
        if (capsuleView2 == null || iVar.getVisibility() == (visibility = capsuleView2.getVisibility())) {
            return;
        }
        iVar.setVisibility(visibility);
    }

    public final void r() {
        AppBrandCapsuleBarPlaceHolderView capsuleView;
        this.f21591h = false;
        p5 p5Var = this.f21587d;
        nb1.k kVarQ0 = p5Var.Q0();
        if (kVarQ0 != null) {
            kVarQ0.f(this);
        }
        i iVar = this.f21592i.f21685c;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("capsuleBarView");
            throw null;
        }
        iVar.removeOnLayoutChangeListener(this);
        rd1.b bVar = p5Var.H;
        Object parent = (bVar == null || (capsuleView = bVar.getCapsuleView()) == null) ? null : capsuleView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.removeOnLayoutChangeListener(this);
        }
        rd1.b bVar2 = p5Var.H;
        if (bVar2 != null) {
            bVar2.removeOnLayoutChangeListener(this);
        }
    }
}
