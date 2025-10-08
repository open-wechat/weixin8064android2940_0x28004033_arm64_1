package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;

/* loaded from: classes6.dex */
public class b7 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final d7 f176961d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f176962e;

    /* renamed from: f, reason: collision with root package name */
    public final View f176963f;

    /* renamed from: g, reason: collision with root package name */
    public View f176964g;

    /* renamed from: h, reason: collision with root package name */
    public FrameLayout f176965h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f176966i;

    /* renamed from: m, reason: collision with root package name */
    public View f176967m;

    /* renamed from: n, reason: collision with root package name */
    public ViewTreeObserver f176968n;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f176969o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f176970p;

    /* renamed from: q, reason: collision with root package name */
    public int f176971q;

    public b7(Context context) {
        this.f176970p = false;
        this.f176962e = context;
        if (context instanceof Activity) {
            this.f176963f = ((ViewGroup) ((Activity) context).getWindow().getDecorView()).findViewById(R.id.content);
        }
        d7 d7Var = new d7(context);
        this.f176961d = d7Var;
        View viewInflate = View.inflate(context, com.tencent.mm.R.layout.e9d, null);
        this.f176964g = viewInflate;
        this.f176965h = (FrameLayout) viewInflate.findViewById(com.tencent.mm.R.id.jhc);
        this.f176966i = (ImageView) this.f176964g.findViewById(com.tencent.mm.R.id.u3a);
        View viewFindViewById = this.f176964g.findViewById(com.tencent.mm.R.id.tmh);
        this.f176967m = viewFindViewById;
        viewFindViewById.setFocusable(true);
        this.f176967m.setClickable(true);
        this.f176967m.setOnClickListener(new w6(this));
        d7Var.setOnDismissListener(new x6(this));
        this.f176970p = b();
        if (oj.p(context) > 0) {
            int iA = lk.a(context, 40);
            this.f176967m.setPadding(iA, lk.a(context, 60) - oj.p(context), iA, 0);
        }
    }

    public final void a(View view, Runnable runnable) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.addListener(new a7(this, runnable));
        objectAnimatorOfFloat.start();
    }

    public final boolean b() {
        Context context = this.f176962e;
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    public void c() {
        d7 d7Var = this.f176961d;
        Context context = this.f176962e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebMenuContainer", "tryHide containerDialog:%s, mContext:%s", d7Var, context);
        if (d7Var != null) {
            if (!(context instanceof Activity)) {
                a(this.f176964g, new z6(this));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebMenuContainer", " cannot dismiss !", null);
            if (context == null || ((Activity) context).isFinishing() || ((Activity) context).isDestroyed()) {
                return;
            }
            a(this.f176964g, new y6(this));
        }
    }

    public void d() {
        this.f176970p = b();
        Object obj = this.f176962e;
        this.f176971q = obj instanceof Activity ? ((Activity) obj).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
        if (this.f176970p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebMenuContainer", "not tryShow for Landscape", null);
        }
        View view = this.f176963f;
        if (view != null) {
            boolean z16 = this.f176968n == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f176968n = viewTreeObserver;
            if (z16) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                if (obj instanceof androidx.lifecycle.y) {
                    ((androidx.lifecycle.y) obj).getLifecycle().a(new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.webview.ui.tools.widget.WebMenuContainer$3
                        @Override // androidx.lifecycle.v
                        public void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m mVar) {
                            if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                                b7 b7Var = this.f176914d;
                                ViewTreeObserver viewTreeObserver2 = b7Var.f176968n;
                                if (viewTreeObserver2 != null) {
                                    if (!viewTreeObserver2.isAlive()) {
                                        b7Var.f176968n = b7Var.f176963f.getViewTreeObserver();
                                    }
                                    b7Var.f176968n.removeGlobalOnLayoutListener(b7Var);
                                    b7Var.f176968n = null;
                                }
                                yVar.getLifecycle().c(this);
                            }
                        }
                    });
                }
            }
        }
        d7 d7Var = this.f176961d;
        if (d7Var != null) {
            d7Var.getWindow().addFlags(Integer.MIN_VALUE);
            d7Var.getWindow().clearFlags(8);
            d7Var.getWindow().clearFlags(131072);
            d7Var.getWindow().clearFlags(128);
            d7Var.getWindow().getDecorView().setSystemUiVisibility(0);
            if (!(obj instanceof Activity) || ((Activity) obj).isFinishing()) {
                return;
            }
            ImageView imageView = this.f176966i;
            if (imageView != null) {
                if (this.f176970p) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                }
            }
            d7Var.show();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f176964g, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        d7 d7Var = this.f176961d;
        if (d7Var != null && d7Var.isShowing()) {
            View view = this.f176963f;
            if (view == null || !(view.isShown() || view.getVisibility() == 0)) {
                c();
                return;
            }
            if (d7Var != null && d7Var.isShowing()) {
                if (this.f176970p == b()) {
                    int i16 = this.f176971q;
                    Context context = this.f176962e;
                    if (i16 == (context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        return;
                    }
                }
                c();
            }
        }
    }
}
