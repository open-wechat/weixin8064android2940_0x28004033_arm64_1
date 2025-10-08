package com.tencent.mm.plugin.webview.ui.tools;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.webview.RepairerConfigThirdPartyDisclaimer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class l7 implements p {

    /* renamed from: a */
    public k7 f175581a;

    /* renamed from: b */
    public ImageView f175582b;

    /* renamed from: c */
    public LogoWebViewWrapper f175583c;

    /* renamed from: j */
    public ValueAnimator f175590j;

    /* renamed from: k */
    public ViewPropertyAnimator f175591k;

    /* renamed from: l */
    public float f175592l;

    /* renamed from: m */
    public View f175593m;

    /* renamed from: n */
    public View f175594n;

    /* renamed from: o */
    public TextView f175595o;

    /* renamed from: q */
    public boolean f175597q;

    /* renamed from: d */
    public int f175584d = 0;

    /* renamed from: e */
    public boolean f175585e = false;

    /* renamed from: f */
    public boolean f175586f = false;

    /* renamed from: g */
    public boolean f175587g = false;

    /* renamed from: h */
    public int f175588h = 0;

    /* renamed from: i */
    public float f175589i = 0.0f;

    /* renamed from: p */
    public boolean f175596p = true;

    public l7() {
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        this.f175597q = true ^ ga5.a.f236988a.a();
    }

    public void a() {
        this.f175585e = false;
        i();
        if (!this.f175596p || this.f175594n == null) {
            return;
        }
        e(false);
        LogoWebViewWrapper logoWebViewWrapper = this.f175583c;
        if (logoWebViewWrapper != null) {
            logoWebViewWrapper.setReleaseTargetHeight(0);
        }
        g();
    }

    public void b() {
        View view = this.f175594n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewPullDownLogoDelegate", "hidePullDownInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewPullDownLogoDelegate", "hidePullDownInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void c(int i16, boolean z16) {
        ImageView imageView = this.f175582b;
        if (imageView != null) {
            String.valueOf(imageView.getVisibility());
        }
        ImageView imageView2 = this.f175582b;
        if (imageView2 != null) {
            imageView2.getDrawable().toString();
        }
        ImageView imageView3 = this.f175582b;
        if (imageView3 != null) {
            String.valueOf(imageView3.getAlpha());
        }
        if (this.f175585e) {
            if (i16 == 0) {
                this.f175587g = false;
            }
            if (this.f175582b == null) {
                return;
            }
            if (z16) {
                int iAbs = Math.abs(i16);
                int i17 = this.f175584d;
                if (iAbs >= i17) {
                    LogoWebViewWrapper logoWebViewWrapper = this.f175583c;
                    if (logoWebViewWrapper != null) {
                        logoWebViewWrapper.setReleaseTargetHeight(i17);
                    }
                } else {
                    LogoWebViewWrapper logoWebViewWrapper2 = this.f175583c;
                    if (logoWebViewWrapper2 != null) {
                        logoWebViewWrapper2.setReleaseTargetHeight(0);
                    }
                }
            } else if (Math.abs(i16) > this.f175584d && !this.f175586f) {
                h();
                return;
            } else if (this.f175586f) {
                return;
            }
            ImageView imageView4 = this.f175582b;
            if (imageView4 != null && imageView4.getAlpha() < 1.0f && this.f175591k == null && z16) {
                ViewPropertyAnimator duration = this.f175582b.animate().alpha(1.0f).setDuration(500L);
                this.f175591k = duration;
                duration.setListener(new j7(this));
                this.f175591k.start();
            }
            if (!this.f175587g) {
                int i18 = -i16;
                int i19 = i18 - this.f175588h;
                int i26 = Math.abs(i16) >= this.f175584d ? i19 * 5 : i19 * 2;
                this.f175588h = i18;
                float width = this.f175582b.getWidth() / 2.0f;
                this.f175589i -= i26;
                this.f175582b.setScaleType(ImageView.ScaleType.MATRIX);
                Matrix imageMatrix = this.f175582b.getImageMatrix();
                imageMatrix.postRotate(-i26, width, this.f175582b.getHeight() / 2.0f);
                this.f175582b.setImageMatrix(imageMatrix);
                this.f175582b.setImageResource(R.drawable.ci6);
            }
            this.f175582b.invalidate();
        }
    }

    public void d() {
        LogoWebViewWrapper logoWebViewWrapper = this.f175583c;
        if (logoWebViewWrapper != null) {
            FrameLayout frameLayout = logoWebViewWrapper.f173555e;
            if (frameLayout != null) {
                frameLayout.removeView(logoWebViewWrapper.f173554d);
                logoWebViewWrapper.f173554d = null;
            }
            this.f175583c.f173566s = null;
        }
        View view = this.f175593m;
        if (view != null) {
            ((ViewGroup) view).removeAllViews();
        }
        this.f175583c = null;
        this.f175582b = null;
        this.f175588h = 0;
        ValueAnimator valueAnimator = this.f175590j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f175590j = null;
        }
    }

    public void e(boolean z16) {
        LogoWebViewWrapper logoWebViewWrapper = this.f175583c;
        if (logoWebViewWrapper == null || logoWebViewWrapper.f173563p == z16) {
            return;
        }
        logoWebViewWrapper.f173563p = z16;
        if (z16) {
            logoWebViewWrapper.f173557g = false;
            logoWebViewWrapper.f173562o = 0;
        }
        b();
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        this.f175597q = !ga5.a.f236988a.a() || z16;
    }

    public void f(String str) {
        if (!this.f175596p || this.f175597q) {
            e(true);
            View view = this.f175594n;
            if (view == null || view.getVisibility() != 0) {
                return;
            }
            b();
            return;
        }
        if (this.f175595o != null) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                this.f175595o.setVisibility(8);
                return;
            }
            String host = Uri.parse(str).getHost();
            if (com.tencent.mm.sdk.platformtools.x8.K0(host) || qy1.d.g().c(new RepairerConfigThirdPartyDisclaimer()) == 1) {
                this.f175595o.setVisibility(8);
                return;
            }
            String string = this.f175595o.getContext().getString(R.string.l6m, host);
            this.f175595o.setVisibility(0);
            this.f175595o.setText(string);
            e(false);
        }
    }

    public void g() {
        View view = this.f175594n;
        if (view == null || this.f175597q) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewPullDownLogoDelegate", "showPullDownInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewPullDownLogoDelegate", "showPullDownInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public float getStartLoadingStep() {
        return this.f175592l;
    }

    public void h() {
        ImageView imageView;
        LogoWebViewWrapper logoWebViewWrapper;
        gj4.m mVar;
        if (this.f175586f || (imageView = this.f175582b) == null || (logoWebViewWrapper = this.f175583c) == null) {
            return;
        }
        this.f175586f = true;
        logoWebViewWrapper.f173563p = true;
        logoWebViewWrapper.f173557g = false;
        logoWebViewWrapper.f173562o = 0;
        imageView.clearAnimation();
        ValueAnimator valueAnimator = this.f175590j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f16 = this.f175589i;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "startLoadingStep", 0.0f + f16, f16 + 354.0f);
        this.f175590j = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(960L);
        this.f175590j.setRepeatMode(1);
        this.f175590j.setRepeatCount(-1);
        this.f175590j.setInterpolator(new LinearInterpolator());
        this.f175590j.start();
        k7 k7Var = this.f175581a;
        if (k7Var == null || (mVar = ((ha) k7Var).f174764a.f173806x0) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onPullDownRefresh fail, not ready", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onPullDownRefresh success, ready", null);
            com.tencent.mm.sdk.platformtools.x3.h(new gj4.x1(mVar, gj4.m.s(gj4.x2.c("onPullDownRefresh", null, mVar.f247439q, mVar.f247440r))));
        }
    }

    public void i() {
        if (this.f175586f) {
            this.f175587g = true;
            this.f175586f = false;
            LogoWebViewWrapper logoWebViewWrapper = this.f175583c;
            if (logoWebViewWrapper != null && this.f175585e) {
                logoWebViewWrapper.f173563p = false;
            }
            ValueAnimator valueAnimator = this.f175590j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            LogoWebViewWrapper logoWebViewWrapper2 = this.f175583c;
            if (logoWebViewWrapper2 != null) {
                logoWebViewWrapper2.b(0, 250L);
            }
            ImageView imageView = this.f175582b;
            if (imageView != null) {
                imageView.animate().alpha(0.0f).setDuration(500L).start();
            }
        }
    }

    public void setStartLoadingStep(float f16) {
        this.f175592l = f16;
        this.f175582b.setScaleType(ImageView.ScaleType.MATRIX);
        this.f175582b.getImageMatrix().setRotate(f16, this.f175582b == null ? 0.0f : r1.getWidth() / 2.0f, this.f175582b != null ? r4.getHeight() / 2.0f : 0.0f);
        this.f175589i = f16;
        this.f175582b.invalidate();
    }
}
