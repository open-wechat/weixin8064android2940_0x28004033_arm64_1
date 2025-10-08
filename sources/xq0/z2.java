package xq0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButtonCircularCustomProgressBar;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButtonCircularProgressBar;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class z2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordButton f426862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f426864f;

    public z2(RecordButton recordButton, boolean z16, ViewPropertyAnimator viewPropertyAnimator) {
        this.f426862d = recordButton;
        this.f426863e = z16;
        this.f426864f = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButton", "outerView ani end", null);
        RecordButton recordButton = this.f426862d;
        RecordButtonCircularCustomProgressBar recordButtonCircularCustomProgressBar = recordButton.f65420h;
        if (recordButtonCircularCustomProgressBar != null) {
            recordButtonCircularCustomProgressBar.setVisibility(0);
        }
        StringBuilder sb6 = new StringBuilder("startProgress ");
        sb6.append(recordButton.f65433x);
        sb6.append(", ");
        sb6.append(recordButton.f65434y);
        sb6.append(", ");
        sb6.append(recordButton.isEnabled());
        sb6.append(", ");
        boolean z16 = this.f426863e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.RecordButton", sb6.toString(), new Object[0]);
        if (recordButton.f65425p) {
            recordButton.f65435z = System.currentTimeMillis();
            if (z16) {
                a0 a0Var = recordButton.f65421i;
                if (a0Var != null) {
                    ((ShootComposingPluginLayout) ((e3) a0Var).f426326a.f426371e).q0();
                }
            } else {
                a0 a0Var2 = recordButton.f65421i;
                if (a0Var2 != null) {
                    ((ShootComposingPluginLayout) ((e3) a0Var2).f426326a.f426371e).q0();
                }
            }
            recordButton.f65426q = true;
            RecordButtonCircularProgressBar recordButtonCircularProgressBar = recordButton.f65419g;
            if (recordButtonCircularProgressBar != null) {
                recordButtonCircularProgressBar.setVisibility(recordButton.F ? 0 : 8);
            }
            RecordButtonCircularProgressBar recordButtonCircularProgressBar2 = recordButton.f65419g;
            if (recordButtonCircularProgressBar2 != null) {
                recordButtonCircularProgressBar2.f65449m = 0.0f;
                recordButtonCircularProgressBar2.invalidate();
            }
            RecordButtonCircularProgressBar recordButtonCircularProgressBar3 = recordButton.f65419g;
            if (recordButtonCircularProgressBar3 != null) {
                int i16 = recordButton.f65433x;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButtonCircularProgressBar", "setInitData >> " + i16 + ", " + recordButton.f65434y, null);
                recordButtonCircularProgressBar3.f65450n = (float) i16;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordButton", "startProgress but is enable, is cancel", null);
        }
        this.f426864f.setListener(null);
    }
}
