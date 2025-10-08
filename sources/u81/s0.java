package u81;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;

/* loaded from: classes8.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371407e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f371408f;

    public s0(c1 c1Var, boolean z16, boolean z17) {
        this.f371406d = c1Var;
        this.f371407e = z16;
        this.f371408f = z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1Var = this.f371406d;
        Context context = c1Var.f371316a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        w wVar = new w(context, false, c1Var.f371318c, c1Var.f371320e, this.f371407e, 2, null);
        c1Var.f371321f = wVar;
        wVar.f371432x = new o0(c1Var);
        wVar.f371431w = new p0(this.f371407e, c1Var);
        wVar.f371430v = new r0(c1Var, this.f371408f);
        wVar.f371424p = wVar.c();
        wVar.f371425q = wVar.b();
        if (wVar.f371418g != null) {
            View view = wVar.f371420i;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            Context context2 = wVar.f371419h;
            boolean z16 = wVar.f371429u;
            if (z16) {
                wVar.f371422n = (int) (lk.e(context2, R.dimen.f36956pj) * 6.5d);
            }
            layoutParams2.height = wVar.f371422n;
            boolean z17 = wVar.f371424p;
            View view2 = wVar.f371426r;
            if (z17 && view2 != null) {
                Rect rect = new Rect();
                view2.getWindowVisibleDisplayFrame(rect);
                if (z16) {
                    layoutParams2.width = (int) (((rect.right * 1.0f) * 4) / 10);
                    if (nk.m(context2)) {
                        layoutParams2.height = rect.bottom - nk.j(context2);
                    } else {
                        layoutParams2.height = rect.bottom;
                    }
                } else {
                    layoutParams2.width = rect.right;
                }
            }
            View view3 = wVar.f371420i;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            view3.setLayoutParams(layoutParams2);
            Dialog dialog = wVar.f371418g;
            if (dialog == null) {
                kotlin.jvm.internal.o.o("mBottomSheetDialog");
                throw null;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
            if (com.tencent.mm.plugin.appbrand.utils.d.f85163e.isEnable() || !wVar.f371428t) {
                Dialog dialog2 = wVar.f371418g;
                if (dialog2 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window2 = dialog2.getWindow();
                if (window2 != null) {
                    window2.clearFlags(8);
                }
                Dialog dialog3 = wVar.f371418g;
                if (dialog3 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window3 = dialog3.getWindow();
                if (window3 != null) {
                    window3.clearFlags(131072);
                }
                Dialog dialog4 = wVar.f371418g;
                if (dialog4 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window4 = dialog4.getWindow();
                if (window4 != null) {
                    window4.clearFlags(128);
                }
                Dialog dialog5 = wVar.f371418g;
                if (dialog5 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window5 = dialog5.getWindow();
                View decorView = window5 != null ? window5.getDecorView() : null;
                if (decorView != null) {
                    decorView.setSystemUiVisibility(0);
                }
            } else {
                Dialog dialog6 = wVar.f371418g;
                if (dialog6 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window6 = dialog6.getWindow();
                if (window6 != null) {
                    window6.setFlags(8, 8);
                }
                Dialog dialog7 = wVar.f371418g;
                if (dialog7 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window7 = dialog7.getWindow();
                if (window7 != null) {
                    window7.addFlags(131200);
                }
                Dialog dialog8 = wVar.f371418g;
                if (dialog8 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window8 = dialog8.getWindow();
                View decorView2 = window8 != null ? window8.getDecorView() : null;
                if (decorView2 != null) {
                    decorView2.setSystemUiVisibility(6);
                }
            }
            BottomSheetBehavior bottomSheetBehavior = wVar.f371423o;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = false;
            }
            if (view2 != null) {
                boolean z18 = wVar.f371427s == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                wVar.f371427s = viewTreeObserver;
                if (z18) {
                    kotlin.jvm.internal.o.d(viewTreeObserver);
                    viewTreeObserver.addOnGlobalLayoutListener(wVar);
                }
            }
            if (context2 instanceof Activity) {
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context2).isFinishing()) {
                    return;
                }
                Dialog dialog9 = wVar.f371418g;
                if (dialog9 != null) {
                    dialog9.show();
                } else {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
            }
        }
    }
}
