package r05;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.i0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f341353a;

    /* renamed from: b, reason: collision with root package name */
    public float f341354b;

    /* renamed from: c, reason: collision with root package name */
    public float f341355c;

    /* renamed from: d, reason: collision with root package name */
    public float f341356d;

    /* renamed from: e, reason: collision with root package name */
    public float f341357e;

    /* renamed from: f, reason: collision with root package name */
    public float f341358f;

    /* renamed from: g, reason: collision with root package name */
    public float f341359g;

    public j(WeakReference halfScreenWebView) {
        o.g(halfScreenWebView, "halfScreenWebView");
        this.f341353a = halfScreenWebView;
    }

    public static void a(j jVar, View view, View view2, int i16, float f16, boolean z16, View view3, int i17, Object obj) {
        float f17 = (i17 & 8) != 0 ? 1.0f : f16;
        boolean z17 = (i17 & 16) != 0 ? true : z16;
        View view4 = (i17 & 32) != 0 ? null : view3;
        jVar.getClass();
        if (view == null || view2 == null) {
            return;
        }
        view.setOnTouchListener(new i(view4, jVar, new g0(), f17, view, z17, view2, i16));
    }

    public final void b(View view, int i16) {
        if (view == null) {
            return;
        }
        float f16 = this.f341358f;
        float f17 = i16;
        WeakReference weakReference = this.f341353a;
        if (f16 > f17) {
            i0 i0Var = (i0) weakReference.get();
            if (i0Var != null) {
                i0Var.cancel();
            }
        } else {
            if (!(f16 == 0.0f)) {
                if (f16 == 0.0f) {
                    m2.s("MicroMsg.HalfScreenDialogDragHelper", "animateDialogVerticalTranslation start equals end and ignore", null);
                } else {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.setDuration(350L);
                    valueAnimatorOfFloat.addUpdateListener(new e(view));
                    valueAnimatorOfFloat.addListener(new f(this, 0.0f));
                    valueAnimatorOfFloat.start();
                }
            }
        }
        float f18 = this.f341359g;
        if (f18 > f17) {
            i0 i0Var2 = (i0) weakReference.get();
            if (i0Var2 != null) {
                i0Var2.cancel();
                return;
            }
            return;
        }
        if (f18 == 0.0f) {
            return;
        }
        if (f18 == 0.0f) {
            m2.s("MicroMsg.HalfScreenDialogDragHelper", "animateDialogVerticalTranslation start equals end and ignore", null);
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f18, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat2.setDuration(350L);
        valueAnimatorOfFloat2.addUpdateListener(new g(view));
        valueAnimatorOfFloat2.addListener(new h(this, 0.0f));
        valueAnimatorOfFloat2.start();
    }
}
