package s65;

import android.view.ViewTreeObserver;
import com.tencent.mm.view.AnimationLayout;

/* loaded from: classes3.dex */
public class g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f352443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimationLayout f352444e;

    public g(AnimationLayout animationLayout, Runnable runnable) {
        this.f352444e = animationLayout;
        this.f352443d = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f352444e.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f352443d.run();
        return true;
    }
}
