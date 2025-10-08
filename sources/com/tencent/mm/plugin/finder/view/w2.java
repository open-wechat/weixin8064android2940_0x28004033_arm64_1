package com.tencent.mm.plugin.finder.view;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class w2 implements ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup A;
    public View B;
    public View C;

    /* renamed from: d, reason: collision with root package name */
    public Dialog f125214d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f125215e;

    /* renamed from: f, reason: collision with root package name */
    public View f125216f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f125217g;

    /* renamed from: h, reason: collision with root package name */
    public int f125218h;

    /* renamed from: i, reason: collision with root package name */
    public int f125219i;

    /* renamed from: m, reason: collision with root package name */
    public final View f125220m;

    /* renamed from: n, reason: collision with root package name */
    public ViewTreeObserver f125221n;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f125223p;

    /* renamed from: q, reason: collision with root package name */
    public BottomSheetBehavior f125224q;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f125226s;

    /* renamed from: t, reason: collision with root package name */
    public View f125227t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f125228u;

    /* renamed from: v, reason: collision with root package name */
    public final int f125229v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f125230w;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f125232y;

    /* renamed from: z, reason: collision with root package name */
    public ViewGroup f125233z;

    /* renamed from: o, reason: collision with root package name */
    public boolean f125222o = false;

    /* renamed from: r, reason: collision with root package name */
    public v2 f125225r = null;

    /* renamed from: x, reason: collision with root package name */
    public boolean f125231x = false;
    public final LinkedList D = new LinkedList();

    public w2(Context context) {
        this.f125217g = false;
        this.f125223p = false;
        this.f125215e = context;
        this.f125223p = false;
        if (context instanceof Activity) {
            this.f125220m = ((ViewGroup) ((Activity) context).getWindow().getDecorView()).findViewById(R.id.content);
        }
        this.f125229v = 0;
        this.f125214d = new o9.i(context, com.tencent.mm.R.style.do_res_0x7f1100fe);
        View viewInflate = View.inflate(context, com.tencent.mm.R.layout.b3b, null);
        this.f125216f = viewInflate;
        this.f125232y = (ViewGroup) viewInflate.findViewById(com.tencent.mm.R.id.av5);
        this.f125233z = (ViewGroup) this.f125216f.findViewById(com.tencent.mm.R.id.avd);
        this.f125226s = (LinearLayout) this.f125216f.findViewById(com.tencent.mm.R.id.f40154av3);
        this.f125227t = this.f125216f.findViewById(com.tencent.mm.R.id.b5t);
        this.f125228u = (TextView) this.f125216f.findViewById(com.tencent.mm.R.id.b5u);
        this.A = (ViewGroup) this.f125216f.findViewById(com.tencent.mm.R.id.gxy);
        this.B = this.f125216f.findViewById(com.tencent.mm.R.id.f41689gy1);
        this.C = this.f125216f.findViewById(com.tencent.mm.R.id.gxz);
        this.f125226s.setOnClickListener(new p2(this));
        this.f125217g = d();
        this.f125214d.requestWindowFeature(1);
        this.f125214d.setContentView(this.f125216f);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f125216f.getParent());
        this.f125224q = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.B(3);
        }
        this.f125214d.setOnDismissListener(new q2(this));
    }

    public w2 a() throws Resources.NotFoundException {
        this.A.setVisibility(0);
        this.f125230w = true;
        this.f125231x = true;
        float dimension = this.f125216f.getContext().getResources().getDimension(com.tencent.mm.R.dimen.f36539dj);
        float dimension2 = this.f125216f.getContext().getResources().getDimension(com.tencent.mm.R.dimen.f36506cn);
        float dimension3 = this.f125216f.getContext().getResources().getDimension(com.tencent.mm.R.dimen.f36462bl);
        this.f125224q.f26084z = new r2(this, dimension, dimension3, dimension2);
        return this;
    }

    public void b() {
        this.f125232y.setBackgroundColor(this.f125215e.getResources().getColor(com.tencent.mm.R.color.a9e));
    }

    public void c(boolean z16) {
        LinearLayout linearLayout = this.f125226s;
        if (linearLayout == null) {
            return;
        }
        if (z16) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
    }

    public final boolean d() {
        return this.f125215e.getResources().getConfiguration().orientation == 2;
    }

    public boolean e() {
        Dialog dialog = this.f125214d;
        return dialog != null && dialog.isShowing();
    }

    public w2 f(int i16) {
        LayoutInflater.from(this.f125216f.getContext()).inflate(i16, this.f125232y, true);
        return this;
    }

    public w2 g(View view, FrameLayout.LayoutParams layoutParams) {
        this.f125232y.addView(view, 0, layoutParams);
        return this;
    }

    public void h() {
        Dialog dialog = this.f125214d;
        if (dialog != null) {
            Context context = this.f125215e;
            if (!(context instanceof Activity)) {
                dialog.dismiss();
            } else if (context != null && !((Activity) context).isFinishing() && !((Activity) context).isDestroyed()) {
                this.f125214d.dismiss();
            }
            BottomSheetBehavior bottomSheetBehavior = this.f125224q;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        this.f125217g = d();
        Context context = this.f125215e;
        this.f125218h = context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
        this.f125216f.setTranslationY(0.0f);
        if (this.f125214d != null) {
            ((ViewGroup) this.f125216f.getParent()).setVisibility(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f125216f.getLayoutParams();
            boolean z16 = this.f125223p;
            View view = this.f125220m;
            if (!z16 && this.f125217g && view != null) {
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                layoutParams.width = Math.min(rect.right, rect.bottom);
                layoutParams.gravity = 1;
                ViewParent parent = this.f125216f.getParent();
                if (parent instanceof View) {
                    ((View) parent).setOnTouchListener(new s2(this, parent));
                }
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup.getLayoutParams() instanceof androidx.coordinatorlayout.widget.c) {
                        if (!this.f125231x) {
                            androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) viewGroup.getLayoutParams();
                            t2 t2Var = new t2(this);
                            t2Var.f26084z = new u2(this);
                            cVar.b(t2Var);
                            this.f125224q = t2Var;
                        }
                        BottomSheetBehavior bottomSheetBehavior = this.f125224q;
                        if (bottomSheetBehavior != null) {
                            int i16 = this.f125229v;
                            if (i16 > 0) {
                                bottomSheetBehavior.B(4);
                                this.f125224q.A(i16);
                            } else {
                                bottomSheetBehavior.B(3);
                            }
                        }
                    }
                }
            }
            this.f125216f.setLayoutParams(layoutParams);
            this.f125214d.getWindow().addFlags(Integer.MIN_VALUE);
            this.f125214d.getWindow().clearFlags(8);
            this.f125214d.getWindow().clearFlags(131072);
            this.f125214d.getWindow().clearFlags(128);
            this.f125214d.getWindow().getDecorView().setSystemUiVisibility(0);
            if (view != null) {
                boolean z17 = this.f125221n == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f125221n = viewTreeObserver;
                if (z17) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                }
            }
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                this.f125214d.show();
            }
            BottomSheetBehavior bottomSheetBehavior2 = this.f125224q;
            if (bottomSheetBehavior2 != null) {
                bottomSheetBehavior2.f26074p = this.f125230w;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (e()) {
            View view = this.f125220m;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                h();
                return;
            }
            if (e()) {
                if (this.f125217g == d()) {
                    int i16 = this.f125218h;
                    Context context = this.f125215e;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        if (this.f125219i != this.f125232y.getHeight()) {
                            this.f125219i = this.f125232y.getHeight();
                            int width = this.f125232y.getWidth();
                            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f125233z.getLayoutParams();
                            ((ViewGroup.MarginLayoutParams) layoutParams).height = this.f125219i;
                            ((ViewGroup.MarginLayoutParams) layoutParams).width = width;
                            this.f125233z.setLayoutParams(layoutParams);
                            if (this.f125233z.getParent() instanceof ConstraintLayout) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) this.f125233z.getParent();
                                androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                                cVar.c(constraintLayout);
                                cVar.d(this.f125233z.getId(), 2, 0, 2);
                                cVar.d(this.f125233z.getId(), 4, 0, 4);
                                cVar.a(constraintLayout);
                                constraintLayout.setConstraintSet(null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                h();
            }
        }
    }
}
