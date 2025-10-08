package fm0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.media.camera.view.control.ImproveCameraFocusView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class m extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveCameraFocusView f231639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f231640e;

    public m(ImproveCameraFocusView improveCameraFocusView, h hVar) {
        this.f231639d = improveCameraFocusView;
        this.f231640e = hVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation, boolean z16) {
        h hVar;
        o.g(animation, "animation");
        m2.j("MicroMsg.ImproveCameraFocusView", "move ani is finish " + Thread.currentThread().getName(), null);
        ImproveCameraFocusView improveCameraFocusView = this.f231639d;
        if (improveCameraFocusView.A != null && (hVar = this.f231640e) != null) {
            ((c) hVar).a(true);
        }
        improveCameraFocusView.f64920w = false;
    }
}
