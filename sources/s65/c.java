package s65;

import android.view.ViewTreeObserver;
import com.tencent.mm.view.AnimationLayout;

/* loaded from: classes3.dex */
public class c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f352367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimationLayout f352368e;

    public c(AnimationLayout animationLayout, Runnable runnable) {
        this.f352368e = animationLayout;
        this.f352367d = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f352368e.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f352367d.run();
        return true;
    }
}
