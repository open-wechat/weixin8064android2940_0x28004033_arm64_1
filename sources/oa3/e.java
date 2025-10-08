package oa3;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f317516d;

    /* renamed from: e, reason: collision with root package name */
    public Dialog f317517e;

    /* renamed from: f, reason: collision with root package name */
    public View f317518f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f317519g;

    /* renamed from: h, reason: collision with root package name */
    public int f317520h;

    /* renamed from: i, reason: collision with root package name */
    public final View f317521i;

    /* renamed from: m, reason: collision with root package name */
    public ViewTreeObserver f317522m;

    /* renamed from: n, reason: collision with root package name */
    public BottomSheetBehavior f317523n;

    public e(Context context, boolean z16) {
        this.f317516d = context;
        if (context instanceof Activity) {
            View decorView = ((Activity) context).getWindow().getDecorView();
            kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.f317521i = ((ViewGroup) decorView).findViewById(R.id.cgi);
        }
        kotlin.jvm.internal.o.d(context);
        this.f317517e = new o9.i(context, R.style.do_res_0x7f1100fe);
        this.f317518f = View.inflate(context, R.layout.c4d, null);
        this.f317519g = a();
        View view = this.f317518f;
        if (view != null) {
            Dialog dialog = this.f317517e;
            kotlin.jvm.internal.o.d(dialog);
            dialog.setContentView(view);
            Object parent = view.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) parent);
            this.f317523n = bottomSheetBehaviorY;
            if (bottomSheetBehaviorY != null) {
                bottomSheetBehaviorY.B(3);
            }
            BottomSheetBehavior bottomSheetBehavior = this.f317523n;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26084z = new c();
            }
            Dialog dialog2 = this.f317517e;
            kotlin.jvm.internal.o.d(dialog2);
            dialog2.setOnDismissListener(new d(this));
        }
    }

    public final boolean a() {
        Context context = this.f317516d;
        kotlin.jvm.internal.o.d(context);
        return context.getResources().getConfiguration().orientation == 2;
    }

    public final boolean b() {
        Dialog dialog = this.f317517e;
        if (dialog != null) {
            kotlin.jvm.internal.o.d(dialog);
            if (dialog.isShowing()) {
                return true;
            }
        }
        return false;
    }

    public final void c() {
        Dialog dialog = this.f317517e;
        if (dialog != null) {
            Context context = this.f317516d;
            if (!(context instanceof Activity)) {
                kotlin.jvm.internal.o.d(dialog);
                dialog.dismiss();
            } else if (context != null && !((Activity) context).isFinishing() && !((Activity) context).isDestroyed()) {
                Dialog dialog2 = this.f317517e;
                kotlin.jvm.internal.o.d(dialog2);
                dialog2.dismiss();
            }
            BottomSheetBehavior bottomSheetBehavior = this.f317523n;
            if (bottomSheetBehavior != null) {
                kotlin.jvm.internal.o.d(bottomSheetBehavior);
                bottomSheetBehavior.f26074p = true;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (b()) {
            View view = this.f317521i;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                c();
                return;
            }
            if (b()) {
                if (this.f317519g == a()) {
                    int i16 = this.f317520h;
                    Context context = this.f317516d;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        return;
                    }
                }
                c();
            }
        }
    }
}
