package com.tencent.mm.ui.chatting.view;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes7.dex */
public class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public y0 f190363d;

    /* renamed from: e, reason: collision with root package name */
    public Dialog f190364e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f190365f;

    /* renamed from: g, reason: collision with root package name */
    public final View f190366g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f190367h;

    /* renamed from: i, reason: collision with root package name */
    public int f190368i;

    /* renamed from: m, reason: collision with root package name */
    public final View f190369m;

    /* renamed from: n, reason: collision with root package name */
    public BottomSheetBehavior f190370n;

    /* renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f190371o;

    public j(Context context, View view) {
        this.f190367h = false;
        this.f190366g = view;
        this.f190365f = context;
        if (context instanceof Activity) {
            this.f190369m = ((ViewGroup) ((Activity) context).getWindow().getDecorView()).findViewById(R.id.content);
        }
        this.f190364e = new o9.i(context, com.tencent.mm.R.style.do_res_0x7f1100fe);
        this.f190367h = a();
        Dialog dialog = this.f190364e;
        if (dialog != null) {
            dialog.setContentView(view);
        }
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) view.getParent());
        this.f190370n = bottomSheetBehaviorY;
        bottomSheetBehaviorY.B(3);
        Dialog dialog2 = this.f190364e;
        if (dialog2 != null) {
            dialog2.setOnDismissListener(new h(this));
        }
    }

    public final boolean a() {
        return this.f190365f.getResources().getConfiguration().orientation == 2;
    }

    public void b() {
        Dialog dialog = this.f190364e;
        if (dialog != null) {
            BottomSheetBehavior bottomSheetBehavior = this.f190370n;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = true;
            }
            Context context = this.f190365f;
            if (!(context instanceof Activity)) {
                dialog.dismiss();
            } else {
                if (context == null || ((Activity) context).isFinishing() || ((Activity) context).isDestroyed()) {
                    return;
                }
                this.f190364e.dismiss();
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Dialog dialog = this.f190364e;
        if (dialog != null && dialog.isShowing()) {
            View view = this.f190369m;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                b();
                return;
            }
            Dialog dialog2 = this.f190364e;
            if (dialog2 != null && dialog2.isShowing()) {
                if (this.f190367h == a()) {
                    int i16 = this.f190368i;
                    Context context = this.f190365f;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        return;
                    }
                }
                b();
            }
        }
    }
}
