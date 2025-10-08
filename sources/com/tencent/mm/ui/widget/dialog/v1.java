package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.ui.mk;
import com.tencent.mm.ui.nk;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class v1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public int A;
    public ViewGroup B;
    public ViewGroup C;
    public final LinkedList D;
    public mk E;
    public boolean F;
    public boolean G;
    public boolean H;

    /* renamed from: d */
    public Dialog f198616d;

    /* renamed from: e */
    public Context f198617e;

    /* renamed from: f */
    public View f198618f;

    /* renamed from: g */
    public boolean f198619g;

    /* renamed from: h */
    public int f198620h;

    /* renamed from: i */
    public int f198621i;

    /* renamed from: m */
    public View f198622m;

    /* renamed from: n */
    public ViewTreeObserver f198623n;

    /* renamed from: o */
    public boolean f198624o;

    /* renamed from: p */
    public boolean f198625p;

    /* renamed from: q */
    public boolean f198626q;

    /* renamed from: r */
    public BottomSheetBehavior f198627r;

    /* renamed from: s */
    public e2 f198628s;

    /* renamed from: t */
    public f2 f198629t;

    /* renamed from: u */
    public boolean f198630u;

    /* renamed from: v */
    public LinearLayout f198631v;

    /* renamed from: w */
    public View f198632w;

    /* renamed from: x */
    public TextView f198633x;

    /* renamed from: y */
    public int f198634y;

    /* renamed from: z */
    public boolean f198635z;

    public v1(Context context) {
        this(context, 0);
        this.E = new mk(context);
    }

    public void a() {
        this.B.setBackgroundColor(this.f198617e.getResources().getColor(R.color.a9e));
    }

    public Window b() {
        Dialog dialog = this.f198616d;
        if (dialog != null) {
            return dialog.getWindow();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.ui.widget.dialog.d2 r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.dialog.v1.c(com.tencent.mm.ui.widget.dialog.d2, boolean):void");
    }

    public void d(boolean z16) {
        LinearLayout linearLayout = this.f198631v;
        if (linearLayout == null) {
            return;
        }
        if (z16) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
    }

    public final boolean e() {
        return this.f198617e.getResources().getConfiguration().orientation == 2;
    }

    public boolean f() {
        Dialog dialog = this.f198616d;
        return dialog != null && dialog.isShowing();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(com.tencent.mm.ui.widget.dialog.d2 r14) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.dialog.v1.g(com.tencent.mm.ui.widget.dialog.d2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(com.tencent.mm.ui.widget.dialog.d2 r15) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.dialog.v1.h(com.tencent.mm.ui.widget.dialog.d2):void");
    }

    public void i(boolean z16) {
        Dialog dialog = this.f198616d;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(z16);
            this.f198616d.setCancelable(z16);
        }
    }

    public v1 j(int i16) {
        LayoutInflater.from(this.f198618f.getContext()).inflate(i16, this.B, true);
        return this;
    }

    public v1 k(View view) {
        this.B.addView(view, 0);
        return this;
    }

    public void l(Boolean bool) {
        this.f198625p = bool.booleanValue();
    }

    public void m(e2 e2Var) {
        this.f198628s = e2Var;
    }

    public v1 n(boolean z16) {
        if (this.f198618f != null) {
            if (z16) {
                this.B.setBackgroundResource(R.drawable.b8l);
                this.f198632w.setBackgroundColor(this.f198617e.getResources().getColor(R.color.v));
                this.f198633x.setTextColor(this.f198617e.getResources().getColor(R.color.BW_100_Alpha_0_8));
                this.f198633x.setBackgroundResource(R.drawable.qv);
            } else {
                this.B.setBackgroundResource(R.drawable.b8p);
            }
        }
        return this;
    }

    public void o() {
        Dialog dialog = this.f198616d;
        if (dialog != null) {
            Context context = this.f198617e;
            if (!(context instanceof Activity)) {
                this.f198630u = true;
                dialog.dismiss();
            } else if (context != null && !((Activity) context).isFinishing() && !((Activity) this.f198617e).isDestroyed()) {
                this.f198630u = true;
                this.f198616d.dismiss();
            }
            BottomSheetBehavior bottomSheetBehavior = this.f198627r;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = true;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (f()) {
            View view = this.f198622m;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                o();
                return;
            }
            if (f()) {
                if (this.f198619g == e()) {
                    int i16 = this.f198620h;
                    Context context = this.f198617e;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        if (this.f198621i != this.B.getHeight()) {
                            this.f198621i = this.B.getHeight();
                            int width = this.B.getWidth();
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C.getLayoutParams();
                            layoutParams.height = this.f198621i;
                            layoutParams.width = width;
                            layoutParams.gravity = 85;
                            this.C.setLayoutParams(layoutParams);
                            return;
                        }
                        return;
                    }
                }
                o();
            }
        }
    }

    public void p(boolean z16) {
        this.f198624o = z16;
        o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q() {
        this.f198619g = e();
        Context context = this.f198617e;
        this.f198620h = context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
        if (this.f198616d != null) {
            ((ViewGroup) this.f198618f.getParent()).setVisibility(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f198618f.getLayoutParams();
            if (!this.f198626q && this.f198619g && this.f198622m != null && this.F) {
                Rect rect = new Rect();
                this.f198622m.getWindowVisibleDisplayFrame(rect);
                layoutParams.width = Math.min(rect.right, rect.bottom);
                layoutParams.gravity = 1;
                ViewParent parent = this.f198618f.getParent();
                if (parent instanceof View) {
                    ((View) parent).setOnTouchListener(new a2(this, parent));
                }
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup.getLayoutParams() instanceof androidx.coordinatorlayout.widget.c) {
                        androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) viewGroup.getLayoutParams();
                        b2 b2Var = new b2(this);
                        b2Var.f26084z = new c2(this);
                        cVar.b(b2Var);
                        this.f198627r = b2Var;
                        if (this.f198634y > 0) {
                            b2Var.B(4);
                            this.f198627r.A(this.f198634y);
                        } else {
                            b2Var.B(3);
                        }
                    }
                }
            }
            if (this.f198619g && this.f198622m != null) {
                Rect rect2 = new Rect();
                this.f198622m.getWindowVisibleDisplayFrame(rect2);
                if (this.f198626q) {
                    layoutParams.width = (int) ((rect2.right * 1.0f) / 2.0f);
                    int i16 = this.A;
                    if (i16 != 0) {
                        layoutParams.width = i16;
                    }
                    if (nk.m(this.f198617e)) {
                        layoutParams.height = rect2.bottom - nk.j(this.f198617e);
                    } else {
                        layoutParams.height = rect2.bottom;
                    }
                } else {
                    layoutParams.width = Math.min(rect2.right, rect2.bottom);
                    int i17 = this.A;
                    if (i17 != 0) {
                        layoutParams.width = i17;
                    }
                }
            }
            this.f198618f.setLayoutParams(layoutParams);
            this.f198616d.getWindow().addFlags(Integer.MIN_VALUE);
            if (this.f198625p) {
                this.f198616d.getWindow().setFlags(8, 8);
                this.f198616d.getWindow().addFlags(131200);
                this.f198616d.getWindow().getDecorView().setSystemUiVisibility(6);
            } else {
                this.f198616d.getWindow().clearFlags(8);
                this.f198616d.getWindow().clearFlags(131072);
                this.f198616d.getWindow().clearFlags(128);
                this.f198616d.getWindow().getDecorView().setSystemUiVisibility(0);
            }
            if (this.f198625p && this.G) {
                this.f198616d.getWindow().clearFlags(8);
                this.f198616d.getWindow().clearFlags(131072);
            }
            View view = this.f198622m;
            if (view != null) {
                boolean z16 = this.f198623n == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f198623n = viewTreeObserver;
                if (z16) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                }
            }
            Context context2 = this.f198617e;
            if ((context2 instanceof Activity) && !((Activity) context2).isFinishing()) {
                this.f198616d.show();
            }
            BottomSheetBehavior bottomSheetBehavior = this.f198627r;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26074p = this.f198635z;
            }
        }
    }

    public v1(Context context, int i16) {
        this(context, i16, false, false);
        this.E = new mk(context);
    }

    public v1(Context context, int i16, boolean z16, boolean z17) {
        this.f198619g = false;
        this.f198624o = false;
        this.f198625p = false;
        this.f198626q = false;
        this.f198628s = null;
        this.f198629t = null;
        this.f198630u = false;
        this.A = 0;
        this.D = new LinkedList();
        this.F = true;
        this.G = false;
        this.H = true;
        this.f198617e = context;
        this.E = new mk(context);
        this.f198626q = z17;
        Context context2 = this.f198617e;
        if (context2 instanceof Activity) {
            this.f198622m = ((ViewGroup) ((Activity) context2).getWindow().getDecorView()).findViewById(android.R.id.content);
        }
        this.f198634y = i16;
        Context context3 = this.f198617e;
        if (this.f198626q) {
            this.f198616d = new c(context3);
        } else if (z16) {
            this.f198616d = new x3(context3, R.style.fd);
        } else {
            this.f198616d = new o9.i(context3, R.style.do_res_0x7f1100fe);
        }
        View viewInflate = View.inflate(context3, R.layout.bya, null);
        this.f198618f = viewInflate;
        this.B = (ViewGroup) viewInflate.findViewById(R.id.av5);
        this.C = (ViewGroup) this.f198618f.findViewById(R.id.avd);
        this.f198631v = (LinearLayout) this.f198618f.findViewById(R.id.av3);
        this.f198632w = this.f198618f.findViewById(R.id.b5t);
        this.f198633x = (TextView) this.f198618f.findViewById(R.id.b5u);
        this.f198631v.setOnClickListener(new w1(this));
        this.f198619g = e();
        this.f198616d.requestWindowFeature(1);
        this.f198616d.setContentView(this.f198618f);
        if (!this.f198626q && !z16) {
            BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f198618f.getParent());
            this.f198627r = bottomSheetBehaviorY;
            if (bottomSheetBehaviorY != null) {
                if (this.f198634y > 0) {
                    bottomSheetBehaviorY.B(4);
                    this.f198627r.A(this.f198634y);
                } else {
                    bottomSheetBehaviorY.B(3);
                }
            }
        }
        this.f198616d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.tencent.mm.ui.widget.dialog.v1$$a
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i17, KeyEvent keyEvent) {
                v1 v1Var = this.f198636d;
                boolean z18 = false;
                if (i17 != 4) {
                    v1Var.getClass();
                    return false;
                }
                LinkedList linkedList = v1Var.D;
                if (!linkedList.isEmpty()) {
                    v1Var.g((d2) linkedList.getLast());
                    z18 = true;
                }
                if (!z18 && v1Var.H) {
                    dialogInterface.dismiss();
                }
                return true;
            }
        });
        this.f198616d.setOnDismissListener(new x1(this));
    }
}
