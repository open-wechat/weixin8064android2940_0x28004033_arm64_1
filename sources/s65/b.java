package s65;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.view.AnimationLayout;
import com.tencent.mm.view.ViewAnimHelper$ViewInfo;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f352343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewAnimHelper$ViewInfo f352344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f352345f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Animator.AnimatorListener f352346g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f352347h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AnimationLayout f352348i;

    public b(AnimationLayout animationLayout, View view, ViewAnimHelper$ViewInfo viewAnimHelper$ViewInfo, View view2, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f352348i = animationLayout;
        this.f352343d = view;
        this.f352344e = viewAnimHelper$ViewInfo;
        this.f352345f = view2;
        this.f352346g = animatorListener;
        this.f352347h = animatorUpdateListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f352343d;
        AnimationLayout animationLayout = this.f352348i;
        Rect rect = m6.b(animationLayout, view).f200172d;
        ViewAnimHelper$ViewInfo viewAnimHelper$ViewInfo = this.f352344e;
        float fWidth = (rect.width() * 1.0f) / viewAnimHelper$ViewInfo.f200172d.width();
        float fHeight = (rect.height() * 1.0f) / viewAnimHelper$ViewInfo.f200172d.height();
        float f16 = fWidth > fHeight ? fWidth : 1.0f;
        float f17 = fHeight > fWidth ? fHeight : 1.0f;
        m6.a(animationLayout, this.f352345f, viewAnimHelper$ViewInfo, this.f352346g, (f16 > 1.0f || f17 > 1.0f) ? new a(this, f16, fWidth, fHeight, f17) : null);
    }
}
