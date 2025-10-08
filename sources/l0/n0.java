package l0;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.o1;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class n0 extends c0 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public boolean A;

    /* renamed from: e */
    public final Context f294920e;

    /* renamed from: f */
    public final r f294921f;

    /* renamed from: g */
    public final o f294922g;

    /* renamed from: h */
    public final boolean f294923h;

    /* renamed from: i */
    public final int f294924i;

    /* renamed from: m */
    public final int f294925m;

    /* renamed from: n */
    public final int f294926n;

    /* renamed from: o */
    public final o1 f294927o;

    /* renamed from: r */
    public PopupWindow.OnDismissListener f294930r;

    /* renamed from: s */
    public View f294931s;

    /* renamed from: t */
    public View f294932t;

    /* renamed from: u */
    public f0 f294933u;

    /* renamed from: v */
    public ViewTreeObserver f294934v;

    /* renamed from: w */
    public boolean f294935w;

    /* renamed from: x */
    public boolean f294936x;

    /* renamed from: y */
    public int f294937y;

    /* renamed from: p */
    public final ViewTreeObserver.OnGlobalLayoutListener f294928p = new l0(this);

    /* renamed from: q */
    public final View.OnAttachStateChangeListener f294929q = new m0(this);

    /* renamed from: z */
    public int f294938z = 0;

    public n0(Context context, r rVar, View view, int i16, int i17, boolean z16) {
        this.f294920e = context;
        this.f294921f = rVar;
        this.f294923h = z16;
        this.f294922g = new o(rVar, LayoutInflater.from(context), z16, R.layout.ax);
        this.f294925m = i16;
        this.f294926n = i17;
        Resources resources = context.getResources();
        this.f294924i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.kl));
        this.f294931s = view;
        this.f294927o = new o1(context, null, i16, i17);
        rVar.b(this, context);
    }

    @Override // l0.g0
    public void a(r rVar, boolean z16) {
        if (rVar != this.f294921f) {
            return;
        }
        dismiss();
        f0 f0Var = this.f294933u;
        if (f0Var != null) {
            f0Var.a(rVar, z16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0076  */
    @Override // l0.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(l0.o0 r10) {
        /*
            r9 = this;
            boolean r0 = r10.hasVisibleItems()
            r1 = 0
            if (r0 == 0) goto L7e
            l0.e0 r0 = new l0.e0
            android.content.Context r3 = r9.f294920e
            android.view.View r5 = r9.f294932t
            boolean r6 = r9.f294923h
            int r7 = r9.f294925m
            int r8 = r9.f294926n
            r2 = r0
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            l0.f0 r2 = r9.f294933u
            r0.f294876i = r2
            l0.c0 r3 = r0.f294877j
            if (r3 == 0) goto L23
            r3.g(r2)
        L23:
            boolean r2 = l0.c0.t(r10)
            r0.f294875h = r2
            l0.c0 r3 = r0.f294877j
            if (r3 == 0) goto L30
            r3.n(r2)
        L30:
            android.widget.PopupWindow$OnDismissListener r2 = r9.f294930r
            r0.f294878k = r2
            r2 = 0
            r9.f294930r = r2
            l0.r r2 = r9.f294921f
            r2.c(r1)
            androidx.appcompat.widget.o1 r2 = r9.f294927o
            int r3 = r2.f5275i
            boolean r4 = r2.f5278o
            if (r4 != 0) goto L46
            r2 = r1
            goto L48
        L46:
            int r2 = r2.f5276m
        L48:
            int r4 = r9.f294938z
            android.view.View r5 = r9.f294931s
            java.util.WeakHashMap r6 = g4.o1.f235921a
            int r5 = g4.y0.d(r5)
            int r4 = android.view.Gravity.getAbsoluteGravity(r4, r5)
            r4 = r4 & 7
            r5 = 5
            if (r4 != r5) goto L62
            android.view.View r4 = r9.f294931s
            int r4 = r4.getWidth()
            int r3 = r3 + r4
        L62:
            boolean r4 = r0.b()
            r5 = 1
            if (r4 == 0) goto L6a
            goto L73
        L6a:
            android.view.View r4 = r0.f294873f
            if (r4 != 0) goto L70
            r0 = r1
            goto L74
        L70:
            r0.d(r3, r2, r5, r5)
        L73:
            r0 = r5
        L74:
            if (r0 == 0) goto L7e
            l0.f0 r0 = r9.f294933u
            if (r0 == 0) goto L7d
            r0.d(r10)
        L7d:
            return r5
        L7e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.n0.c(l0.o0):boolean");
    }

    @Override // l0.g0
    public Parcelable d() {
        return null;
    }

    @Override // l0.k0
    public void dismiss() {
        if (isShowing()) {
            this.f294927o.dismiss();
        }
    }

    @Override // l0.g0
    public void e(boolean z16) {
        this.f294936x = false;
        o oVar = this.f294922g;
        if (oVar != null) {
            oVar.notifyDataSetChanged();
        }
    }

    @Override // l0.g0
    public boolean f() {
        return false;
    }

    @Override // l0.g0
    public void g(f0 f0Var) {
        this.f294933u = f0Var;
    }

    @Override // l0.k0
    public ListView getListView() {
        return this.f294927o.f5272f;
    }

    @Override // l0.g0
    public void h(Parcelable parcelable) {
    }

    @Override // l0.k0
    public boolean isShowing() {
        return !this.f294935w && this.f294927o.isShowing();
    }

    @Override // l0.c0
    public void k(r rVar) {
    }

    @Override // l0.c0
    public void m(View view) {
        this.f294931s = view;
    }

    @Override // l0.c0
    public void n(boolean z16) {
        this.f294922g.f294941f = z16;
    }

    @Override // l0.c0
    public void o(int i16) {
        this.f294938z = i16;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f294935w = true;
        this.f294921f.c(true);
        ViewTreeObserver viewTreeObserver = this.f294934v;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f294934v = this.f294932t.getViewTreeObserver();
            }
            this.f294934v.removeGlobalOnLayoutListener(this.f294928p);
            this.f294934v = null;
        }
        this.f294932t.removeOnAttachStateChangeListener(this.f294929q);
        PopupWindow.OnDismissListener onDismissListener = this.f294930r;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i16 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // l0.c0
    public void p(int i16) {
        this.f294927o.f5275i = i16;
    }

    @Override // l0.c0
    public void q(PopupWindow.OnDismissListener onDismissListener) {
        this.f294930r = onDismissListener;
    }

    @Override // l0.c0
    public void r(boolean z16) {
        this.A = z16;
    }

    @Override // l0.c0
    public void s(int i16) {
        o1 o1Var = this.f294927o;
        o1Var.f5276m = i16;
        o1Var.f5278o = true;
    }

    @Override // l0.k0
    public void show() {
        View view;
        boolean z16 = true;
        if (!isShowing()) {
            if (this.f294935w || (view = this.f294931s) == null) {
                z16 = false;
            } else {
                this.f294932t = view;
                o1 o1Var = this.f294927o;
                o1Var.E.setOnDismissListener(this);
                o1Var.f5285v = this;
                o1Var.D = true;
                PopupWindow popupWindow = o1Var.E;
                popupWindow.setFocusable(true);
                View view2 = this.f294932t;
                boolean z17 = this.f294934v == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.f294934v = viewTreeObserver;
                if (z17) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f294928p);
                }
                view2.addOnAttachStateChangeListener(this.f294929q);
                o1Var.f5284u = view2;
                o1Var.f5281r = this.f294938z;
                boolean z18 = this.f294936x;
                Context context = this.f294920e;
                o oVar = this.f294922g;
                if (!z18) {
                    this.f294937y = c0.l(oVar, null, context, this.f294924i);
                    this.f294936x = true;
                }
                o1Var.e(this.f294937y);
                popupWindow.setInputMethodMode(2);
                o1Var.C = this.f294855d;
                o1Var.show();
                b1 b1Var = o1Var.f5272f;
                b1Var.setOnKeyListener(this);
                if (this.A) {
                    r rVar = this.f294921f;
                    if (rVar.f294957s != null) {
                        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.aw, (ViewGroup) b1Var, false);
                        TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                        if (textView != null) {
                            textView.setText(rVar.f294957s);
                        }
                        frameLayout.setEnabled(false);
                        b1Var.addHeaderView(frameLayout, null, false);
                    }
                }
                o1Var.d(oVar);
                o1Var.show();
            }
        }
        if (!z16) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }
}
