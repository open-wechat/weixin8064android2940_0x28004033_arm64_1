package an3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;
import com.tencent.mm.plugin.scanner.box.BoxWebViewContainer;
import com.tencent.mm.plugin.scanner.box.ScanBoxDialog$onDestroyObserver$1;
import wq4.am;
import yb0.m2;

/* loaded from: classes6.dex */
public final class j0 extends androidx.appcompat.app.i0 implements pj1.d, t {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final ScanBoxDialog$onDestroyObserver$1 E;
    public final oh5.g F;

    /* renamed from: f */
    public am f4668f;

    /* renamed from: g */
    public Context f4669g;

    /* renamed from: h */
    public m2 f4670h;

    /* renamed from: i */
    public final g0 f4671i;

    /* renamed from: m */
    public BoxWebView f4672m;

    /* renamed from: n */
    public s0 f4673n;

    /* renamed from: o */
    public u0 f4674o;

    /* renamed from: p */
    public k0 f4675p;

    /* renamed from: q */
    public final BaseBoxDialogView f4676q;

    /* renamed from: r */
    public boolean f4677r;

    /* renamed from: s */
    public int f4678s;

    /* renamed from: t */
    public boolean f4679t;

    /* renamed from: u */
    public boolean f4680u;

    /* renamed from: v */
    public int f4681v;

    /* renamed from: w */
    public float f4682w;

    /* renamed from: x */
    public final boolean f4683x;

    /* renamed from: y */
    public boolean f4684y;

    /* renamed from: z */
    public boolean f4685z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j0(android.content.Context r22, wq4.am r23, com.tencent.mm.plugin.scanner.box.BaseBoxDialogView r24, an3.k0 r25) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 767
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: an3.j0.<init>(android.content.Context, wq4.am, com.tencent.mm.plugin.scanner.box.BaseBoxDialogView, an3.k0):void");
    }

    @Override // androidx.appcompat.app.i0, pj1.d
    public Context I() {
        Context context = this.f4669g;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("mContext");
        throw null;
    }

    @Override // pj1.d
    public BoxWebView J() {
        return this.f4672m;
    }

    @Override // pj1.d
    public void K() {
    }

    @Override // pj1.d
    public qj1.g L() {
        return this.f4673n;
    }

    @Override // pj1.d
    public qj1.f M() {
        return this.f4674o;
    }

    @Override // android.app.Dialog, android.content.DialogInterface, pj1.d
    public void dismiss() {
        BaseBoxDialogView baseBoxDialogView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanBoxDialog", "dismissDialog isShowing: %s", Boolean.valueOf(isShowing()));
        this.D = false;
        if (!isShowing() || (baseBoxDialogView = this.f4676q) == null || baseBoxDialogView.U) {
            return;
        }
        baseBoxDialogView.c(5);
    }

    public void dismissDialog(int i16) {
        isShowing();
        this.f4678s = i16;
        this.D = false;
        if (isShowing() && this.f4677r) {
            super.dismiss();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4677r = true;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        boolean z16;
        if (!isShowing()) {
            super.onBackPressed();
            return;
        }
        BaseBoxDialogView baseBoxDialogView = this.f4676q;
        if (baseBoxDialogView != null) {
            if (!baseBoxDialogView.U) {
                baseBoxDialogView.c(5);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View decorView;
        Resources resources;
        DisplayMetrics displayMetrics;
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanBoxDialog", "onCreate", null);
        if (this.f4679t) {
            Window window = getWindow();
            if (window != null) {
                window.addFlags(100729856);
            }
        } else {
            Window window2 = getWindow();
            if (window2 != null) {
                window2.addFlags(67108864);
            }
        }
        v(1);
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setDimAmount(0.0f);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setWindowAnimations(R.style.ds);
        }
        Window window6 = getWindow();
        if (window6 != null && (decorView = window6.getDecorView()) != null) {
            Context context = decorView.getContext();
            decorView.setMinimumWidth((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? is4.a.B(decorView.getContext()) : displayMetrics.widthPixels);
            decorView.setPadding(0, 0, 0, 0);
        }
        Window window7 = getWindow();
        if (window7 != null && (attributes = window7.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 80;
        }
        BaseBoxDialogView baseBoxDialogView = this.f4676q;
        if (baseBoxDialogView != null) {
            BoxWebView boxWebView = this.f4672m;
            kotlin.jvm.internal.o.d(boxWebView);
            baseBoxDialogView.f149359r = boxWebView;
            boxWebView.O0(new f(baseBoxDialogView));
            BoxWebViewContainer boxWebViewContainer = baseBoxDialogView.f149353o;
            if (boxWebViewContainer == null) {
                kotlin.jvm.internal.o.o("webViewContainer");
                throw null;
            }
            boxWebViewContainer.addView(baseBoxDialogView.f149359r, new RelativeLayout.LayoutParams(-1, -2));
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.f149349i = this;
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setIsFixDialogHeight(this.f4680u);
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setFixDialogHeight(this.f4681v);
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setFixDialogHeightRate(this.f4682w);
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setEnableDialogScroll(this.f4684y);
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setEnableWebViewScroll(this.f4683x);
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setCanceledOnTouchOutside(this.f4685z);
        }
        if (baseBoxDialogView != null) {
            baseBoxDialogView.setEnableScrollRightClose(this.A);
        }
        kotlin.jvm.internal.o.d(baseBoxDialogView);
        setContentView(baseBoxDialogView, new ViewGroup.LayoutParams(-1, -1));
        setOnShowListener(new c0(this));
        setOnDismissListener(new d0(this));
        setOnCancelListener(new e0(this));
        setCancelable(true);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4677r = false;
    }

    @Override // android.app.Dialog
    public void show() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanBoxDialog", "showDialog showAfterWebViewReady: %b, webViewReady: %b", Boolean.valueOf(this.B), Boolean.valueOf(this.C));
        if (!this.B) {
            x();
        } else if (this.C) {
            x();
        } else {
            this.D = true;
        }
    }

    public boolean w() {
        return isShowing() || this.D;
    }

    public final void x() {
        try {
            if (getContext() instanceof Activity) {
                Context context = getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanBoxDialog", "realShowDialog ui is finishing and ignore", null);
                    return;
                }
            }
            super.show();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanBoxDialog", e16, "realShowDialog exception", new Object[0]);
        }
    }
}
