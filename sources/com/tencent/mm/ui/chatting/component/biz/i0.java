package com.tencent.mm.ui.chatting.component.biz;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes6.dex */
public class i0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public Dialog f187102d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f187103e;

    /* renamed from: f, reason: collision with root package name */
    public View f187104f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f187105g;

    /* renamed from: h, reason: collision with root package name */
    public int f187106h;

    /* renamed from: i, reason: collision with root package name */
    public final View f187107i;

    /* renamed from: m, reason: collision with root package name */
    public ViewTreeObserver f187108m;

    /* renamed from: n, reason: collision with root package name */
    public BottomSheetBehavior f187109n;

    public i0(Context context) {
        this.f187105g = false;
        this.f187103e = context;
        if (context instanceof Activity) {
            this.f187107i = ((ViewGroup) ((Activity) context).getWindow().getDecorView()).findViewById(R.id.content);
        }
        o9.i iVar = new o9.i(context, com.tencent.mm.R.style.do_res_0x7f1100fe);
        this.f187102d = iVar;
        iVar.setCanceledOnTouchOutside(false);
        this.f187104f = View.inflate(context, com.tencent.mm.R.layout.f44315kn, null);
        this.f187105g = a();
        this.f187102d.setContentView(this.f187104f);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f187104f.getParent());
        this.f187109n = bottomSheetBehaviorY;
        bottomSheetBehaviorY.B(3);
        this.f187109n.f26084z = new g0(this);
        this.f187102d.setOnDismissListener(new h0(this));
    }

    public final boolean a() {
        return this.f187103e.getResources().getConfiguration().orientation == 2;
    }

    public void b() {
        Dialog dialog = this.f187102d;
        if (dialog != null) {
            Context context = this.f187103e;
            if (!(context instanceof Activity)) {
                dialog.dismiss();
            } else if (context != null && !((Activity) context).isFinishing() && !((Activity) context).isDestroyed()) {
                this.f187102d.dismiss();
            }
            BottomSheetBehavior bottomSheetBehavior = this.f187109n;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = true;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Dialog dialog = this.f187102d;
        if (dialog != null && dialog.isShowing()) {
            View view = this.f187107i;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                b();
                return;
            }
            Dialog dialog2 = this.f187102d;
            if (dialog2 != null && dialog2.isShowing()) {
                if (this.f187105g == a()) {
                    int i16 = this.f187106h;
                    Context context = this.f187103e;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        return;
                    }
                }
                b();
            }
        }
    }
}
