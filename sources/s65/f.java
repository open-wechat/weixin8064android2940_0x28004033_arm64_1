package s65;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.view.AnimationLayout;
import com.tencent.mm.view.ViewAnimHelper$ViewInfo;

/* loaded from: classes3.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f352407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewAnimHelper$ViewInfo f352408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f352409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Animator.AnimatorListener f352410g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f352411h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AnimationLayout f352412i;

    public f(AnimationLayout animationLayout, View view, ViewAnimHelper$ViewInfo viewAnimHelper$ViewInfo, View view2, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f352412i = animationLayout;
        this.f352407d = view;
        this.f352408e = viewAnimHelper$ViewInfo;
        this.f352409f = view2;
        this.f352410g = animatorListener;
        this.f352411h = animatorUpdateListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f352407d;
        AnimationLayout animationLayout = this.f352412i;
        Rect rect = m6.b(animationLayout, view).f200172d;
        ViewAnimHelper$ViewInfo viewAnimHelper$ViewInfo = this.f352408e;
        float fWidth = (rect.width() * 1.0f) / viewAnimHelper$ViewInfo.f200172d.width();
        float fHeight = (rect.height() * 1.0f) / viewAnimHelper$ViewInfo.f200172d.height();
        float f16 = fWidth > fHeight ? fWidth : 1.0f;
        float f17 = fHeight > fWidth ? fHeight : 1.0f;
        m6.a(animationLayout, this.f352409f, viewAnimHelper$ViewInfo, this.f352410g, (f16 > 1.0f || f17 > 1.0f) ? new e(this, f16, fHeight, fWidth, f17) : null);
    }
}
