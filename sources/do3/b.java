package do3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.component.ScanUITopOpButtonComponent;
import go3.z2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanUITopOpButtonComponent f215179d;

    /* renamed from: e */
    public final /* synthetic */ Animator.AnimatorListener f215180e;

    public b(ScanUITopOpButtonComponent scanUITopOpButtonComponent, Animator.AnimatorListener animatorListener) {
        this.f215179d = scanUITopOpButtonComponent;
        this.f215180e = animatorListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        ImageView imageView = this.f215179d.f150191e;
        if (imageView == null) {
            o.o("closeButton");
            throw null;
        }
        z2.b(imageView, true, null);
        Animator.AnimatorListener animatorListener = this.f215180e;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animation);
        }
    }
}
