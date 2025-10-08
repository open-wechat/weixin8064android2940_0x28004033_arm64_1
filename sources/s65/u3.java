package s65;

import android.animation.ValueAnimator;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class u3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f352647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352648e;

    public u3(di5.l lVar, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f352647d = lVar;
        this.f352648e = refreshLoadMoreLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f352647d.invoke(Float.valueOf(this.f352648e.getTranslationY()));
    }
}
