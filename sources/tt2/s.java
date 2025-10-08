package tt2;

import android.animation.Animator;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;

/* loaded from: classes7.dex */
public final class s implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f366994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TouchableGalleryScrollBar f366995e;

    public s(di5.a aVar, TouchableGalleryScrollBar touchableGalleryScrollBar) {
        this.f366994d = aVar;
        this.f366995e = touchableGalleryScrollBar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        di5.a aVar = this.f366994d;
        if (aVar != null) {
            aVar.invoke();
        }
        TouchableGalleryScrollBar touchableGalleryScrollBar = this.f366995e;
        touchableGalleryScrollBar.post(new r(touchableGalleryScrollBar));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
