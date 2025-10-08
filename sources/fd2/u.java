package fd2;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.webview.ui.tools.widget.m6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.rtmp.ui.TXCloudVideoView;
import j11.w0;
import java.lang.ref.WeakReference;
import java.util.List;
import qb2.nc;

/* loaded from: classes6.dex */
public final class u implements w65.d, m6 {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f227904d;

    /* renamed from: e, reason: collision with root package name */
    public final int f227905e;

    /* renamed from: f, reason: collision with root package name */
    public final int f227906f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f227907g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f227908h;

    /* renamed from: i, reason: collision with root package name */
    public WeakReference f227909i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f227910m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f227911n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f227912o;

    /* renamed from: p, reason: collision with root package name */
    public w0 f227913p;

    /* renamed from: q, reason: collision with root package name */
    public final g f227914q;

    public u(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f227904d = activity;
        this.f227905e = oj.p(activity);
        this.f227906f = nk.c(activity);
        this.f227907g = new Rect();
        this.f227908h = new Rect();
        this.f227910m = oh5.h.a(h.f227877d);
        this.f227911n = oh5.h.a(s.f227902d);
        this.f227912o = oh5.h.a(new t(this));
        this.f227914q = new g(this);
    }

    @Override // w65.d
    public void a(float f16) {
        q(k(), this.f227907g, this.f227908h, 1.0f - f16);
    }

    @Override // w65.d
    public void b() {
        m2.j("LiveRestrictVideoTransition", "[onDrawerDetach]", null);
        p();
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        w0 w0Var;
        m2.j("LiveRestrictVideoTransition", "[onDrawerOpen] isOpen=" + z16 + " isBegin=" + z17, null);
        if (!z17 || !z16) {
            if (!z17 && !z16) {
                p();
                return;
            } else {
                if (!z17 || z16) {
                    return;
                }
                g(false);
                return;
            }
        }
        g(true);
        p();
        Rect rect = this.f227908h;
        if (!rect.isEmpty() || (w0Var = this.f227913p) == null) {
            return;
        }
        HalfScreenConfig halfScreenConfig = w0Var.G;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        Activity activity = this.f227904d;
        int i17 = nk.b(activity).y;
        int iH = h();
        TXCloudVideoView tXCloudVideoView = (TXCloudVideoView) ((oh5.n) this.f227910m).getValue();
        Rect rect2 = this.f227907g;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.getGlobalVisibleRect(rect2);
        }
        boolean zN = n();
        int i18 = this.f227905e;
        if (zN) {
            rect.set(i18, 0, ((i17 - halfScreenConfig.f72953x) - i18) + i18, iH);
        } else {
            rect.set(0, i18, iH, ((i17 - i18) - halfScreenConfig.f72936d) + i18);
        }
        m2.j("LiveRestrictVideoTransition", "[calculateViewRect] wh=" + h() + ':' + nk.b(activity).y + " targetRect=" + rect + " sourceRect=" + rect2, null);
    }

    public final void g(boolean z16) {
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        m2.j("LiveRestrictVideoTransition", "[clearScreen] isClean=" + z16 + ' ', null);
        List<aj0.a> list = (List) ((oh5.n) this.f227911n).getValue();
        if (list != null) {
            for (aj0.a aVar : list) {
                int iU0 = aVar.u0();
                ViewGroup viewGroup = aVar.f3734d;
                if (iU0 == 0) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup.animate();
                    if (viewPropertyAnimatorAnimate != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(z16 ? 0.0f : 1.0f);
                        if (viewPropertyAnimatorAlpha != null && (duration = viewPropertyAnimatorAlpha.setDuration(200L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new f(z16, aVar))) != null) {
                            viewPropertyAnimatorWithEndAction.start();
                        }
                    }
                } else if (z16) {
                    viewGroup.setTranslationX(Float.MAX_VALUE);
                } else {
                    viewGroup.setTranslationX(0.0f);
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", z16);
        nc ncVar = nc.f334681a;
        k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            k0Var.statusChange(aj0.b.S2, bundle);
        }
    }

    public final int h() {
        return this.f227904d.getResources().getDisplayMetrics().widthPixels;
    }

    public final View k() {
        Object value = ((oh5.n) this.f227912o).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void l(di5.a aVar) {
        Activity context = this.f227904d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(bd2.v.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        bd2.v vVar = (bd2.v) c1VarA;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((bd2.v) zVar2.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            aVar.invoke();
            return;
        }
        bd2.q qVar = vVar.f14522f;
        if (qVar != null) {
            qVar.d(0L, new r(this, aVar));
        }
    }

    public final boolean n() {
        return this.f227904d.getResources().getConfiguration().orientation == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle o(java.lang.String r11) {
        /*
            r10 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1 = 1
            r2 = 0
            if (r11 == 0) goto L12
            int r3 = r11.length()
            if (r3 != 0) goto L10
            goto L12
        L10:
            r3 = r2
            goto L13
        L12:
            r3 = r1
        L13:
            if (r3 != 0) goto Ldc
            wk5.t r3 = new wk5.t
            java.lang.String r4 = "&"
            r3.<init>(r4)
            java.util.List r11 = r3.e(r11, r2)
            boolean r3 = r11.isEmpty()
            ph5.p0 r4 = ph5.p0.f327427d
            if (r3 != 0) goto L51
            int r3 = r11.size()
            java.util.ListIterator r3 = r11.listIterator(r3)
        L30:
            boolean r5 = r3.hasPrevious()
            if (r5 == 0) goto L51
            java.lang.Object r5 = r3.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L44
            r5 = r1
            goto L45
        L44:
            r5 = r2
        L45:
            if (r5 != 0) goto L30
            int r3 = r3.nextIndex()
            int r3 = r3 + r1
            java.util.List r11 = ph5.n0.I0(r11, r3)
            goto L52
        L51:
            r11 = r4
        L52:
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.Object[] r11 = r11.toArray(r3)
            java.lang.String[] r11 = (java.lang.String[]) r11
            int r3 = r11.length
            r5 = r2
        L5c:
            if (r5 >= r3) goto Ldc
            r6 = r11[r5]
            wk5.t r7 = new wk5.t
            java.lang.String r8 = "="
            r7.<init>(r8)
            java.util.List r6 = r7.e(r6, r2)
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L9a
            int r7 = r6.size()
            java.util.ListIterator r7 = r6.listIterator(r7)
        L79:
            boolean r8 = r7.hasPrevious()
            if (r8 == 0) goto L9a
            java.lang.Object r8 = r7.previous()
            java.lang.String r8 = (java.lang.String) r8
            int r8 = r8.length()
            if (r8 != 0) goto L8d
            r8 = r1
            goto L8e
        L8d:
            r8 = r2
        L8e:
            if (r8 != 0) goto L79
            int r7 = r7.nextIndex()
            int r7 = r7 + r1
            java.util.List r6 = ph5.n0.I0(r6, r7)
            goto L9b
        L9a:
            r6 = r4
        L9b:
            java.lang.String[] r7 = new java.lang.String[r2]
            java.lang.Object[] r6 = r6.toArray(r7)
            java.lang.String[] r6 = (java.lang.String[]) r6
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lcf
            int r7 = r6.length     // Catch: java.lang.Throwable -> Lcf
            r8 = 2
            java.lang.String r9 = "UTF-8"
            if (r7 != r8) goto Lbb
            r7 = r6[r2]     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r7 = java.net.URLDecoder.decode(r7, r9)     // Catch: java.lang.Throwable -> Lcf
            r6 = r6[r1]     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r6 = java.net.URLDecoder.decode(r6, r9)     // Catch: java.lang.Throwable -> Lcf
            r0.putString(r7, r6)     // Catch: java.lang.Throwable -> Lcf
            goto Lc9
        Lbb:
            int r7 = r6.length     // Catch: java.lang.Throwable -> Lcf
            if (r7 != r1) goto Lc9
            r6 = r6[r2]     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r6 = java.net.URLDecoder.decode(r6, r9)     // Catch: java.lang.Throwable -> Lcf
            java.lang.String r7 = ""
            r0.putString(r6, r7)     // Catch: java.lang.Throwable -> Lcf
        Lc9:
            oh5.f0 r6 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> Lcf
            kotlin.Result.m311constructorimpl(r6)     // Catch: java.lang.Throwable -> Lcf
            goto Ld9
        Lcf:
            r6 = move-exception
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m311constructorimpl(r6)
        Ld9:
            int r5 = r5 + 1
            goto L5c
        Ldc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fd2.u.o(java.lang.String):android.os.Bundle");
    }

    public final void p() {
        k().setTranslationX(0.0f);
        k().setTranslationY(0.0f);
        k().setScaleX(1.0f);
        k().setScaleY(1.0f);
    }

    public final void q(View view, Rect rect, Rect rect2, float f16) {
        if (view == null) {
            return;
        }
        if (rect.bottom > rect2.bottom || n()) {
            float fCenterX = (rect2.centerX() - rect.centerX()) * f16;
            float fCenterY = ((rect2.centerY() - rect.centerY()) + ((n() || rect2.height() <= rect.height()) ? 0 : (rect2.height() - rect.height()) / 2)) * f16;
            float fMin = Math.min((rect.width() + ((rect2.width() - rect.width()) * f16)) / rect.width(), (rect.height() + ((rect2.height() - rect.height()) * f16)) / rect.height());
            if (!Float.isNaN(fMin)) {
                view.setScaleX(fMin);
                view.setScaleY(fMin);
            }
            view.setTranslationX(fCenterX);
            view.setTranslationY(fCenterY);
        }
    }
}
