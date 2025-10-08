package bf;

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
public final class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o0 f14915d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14916e;

    /* renamed from: f */
    public final /* synthetic */ boolean f14917f;

    public i0(o0 o0Var, boolean z16, boolean z17) {
        this.f14915d = o0Var;
        this.f14916e = z16;
        this.f14917f = z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0 o0Var = this.f14915d;
        o0Var.f14946f = new c2(o0Var.f14944d, ((o1) o0Var.f14941a).f14958g, false, this.f14916e, o0Var.f14945e, 4, null);
        c2 c2Var = o0Var.f14946f;
        if (c2Var == null) {
            kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
            throw null;
        }
        c2Var.f14892v = new f0(o0Var);
        if (c2Var == null) {
            kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
            throw null;
        }
        c2Var.f14894x = new g0(o0Var, this.f14916e);
        c2 c2Var2 = o0Var.f14946f;
        if (c2Var2 == null) {
            kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
            throw null;
        }
        c2Var2.f14893w = new h0(o0Var, this.f14917f);
        if (c2Var2 == null) {
            kotlin.jvm.internal.o.o("selectDeviceBottomSheet");
            throw null;
        }
        c2Var2.f14886p = c2Var2.d();
        c2Var2.f14887q = c2Var2.c();
        if (c2Var2.f14880g != null) {
            View view = c2Var2.f14882i;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            Context context = c2Var2.f14881h;
            boolean z16 = c2Var2.f14891u;
            if (z16) {
                c2Var2.f14884n = (int) (lk.e(context, R.dimen.pj) * 6.5d);
            }
            layoutParams2.height = c2Var2.f14884n;
            boolean z17 = c2Var2.f14886p;
            View view2 = c2Var2.f14888r;
            if (z17 && view2 != null) {
                Rect rect = new Rect();
                view2.getWindowVisibleDisplayFrame(rect);
                if (z16) {
                    layoutParams2.width = (int) (((rect.right * 1.0f) * 4) / 10);
                    if (nk.m(context)) {
                        layoutParams2.height = rect.bottom - nk.j(context);
                    } else {
                        layoutParams2.height = rect.bottom;
                    }
                } else {
                    layoutParams2.width = rect.right;
                }
            }
            View view3 = c2Var2.f14882i;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            view3.setLayoutParams(layoutParams2);
            Dialog dialog = c2Var2.f14880g;
            if (dialog == null) {
                kotlin.jvm.internal.o.o("mBottomSheetDialog");
                throw null;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
            if (com.tencent.mm.plugin.appbrand.utils.d.f85163e.isEnable() || !c2Var2.f14890t) {
                Dialog dialog2 = c2Var2.f14880g;
                if (dialog2 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window2 = dialog2.getWindow();
                if (window2 != null) {
                    window2.clearFlags(8);
                }
                Dialog dialog3 = c2Var2.f14880g;
                if (dialog3 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window3 = dialog3.getWindow();
                if (window3 != null) {
                    window3.clearFlags(131072);
                }
                Dialog dialog4 = c2Var2.f14880g;
                if (dialog4 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window4 = dialog4.getWindow();
                if (window4 != null) {
                    window4.clearFlags(128);
                }
                Dialog dialog5 = c2Var2.f14880g;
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
                Dialog dialog6 = c2Var2.f14880g;
                if (dialog6 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window6 = dialog6.getWindow();
                if (window6 != null) {
                    window6.setFlags(8, 8);
                }
                Dialog dialog7 = c2Var2.f14880g;
                if (dialog7 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheetDialog");
                    throw null;
                }
                Window window7 = dialog7.getWindow();
                if (window7 != null) {
                    window7.addFlags(131200);
                }
                Dialog dialog8 = c2Var2.f14880g;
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
            BottomSheetBehavior bottomSheetBehavior = c2Var2.f14885o;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = false;
            }
            if (view2 != null) {
                boolean z18 = c2Var2.f14889s == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                c2Var2.f14889s = viewTreeObserver;
                if (z18) {
                    kotlin.jvm.internal.o.d(viewTreeObserver);
                    viewTreeObserver.addOnGlobalLayoutListener(c2Var2);
                }
            }
            if (context instanceof Activity) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                Dialog dialog9 = c2Var2.f14880g;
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
