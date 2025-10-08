package do3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import com.tencent.mm.plugin.scanner.ui.component.ScanUITopOpButtonComponent;
import go3.z2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanUITopOpButtonComponent f215177d;

    /* renamed from: e */
    public final /* synthetic */ Animator.AnimatorListener f215178e;

    public a(ScanUITopOpButtonComponent scanUITopOpButtonComponent, Animator.AnimatorListener animatorListener) {
        this.f215177d = scanUITopOpButtonComponent;
        this.f215178e = animatorListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        ScanUITopOpButtonComponent scanUITopOpButtonComponent = this.f215177d;
        TextView textView = scanUITopOpButtonComponent.f150192f;
        if (textView == null) {
            o.o("cancelButton");
            throw null;
        }
        textView.setAlpha(0.0f);
        TextView textView2 = scanUITopOpButtonComponent.f150192f;
        if (textView2 == null) {
            o.o("cancelButton");
            throw null;
        }
        z2.b(textView2, true, null);
        Animator.AnimatorListener animatorListener = this.f215178e;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animation);
        }
    }
}
