package kk1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizContactInfoDialogFragment f290830d;

    public c(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        this.f290830d = bizContactInfoDialogFragment;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        BizContactInfoDialogFragment bizContactInfoDialogFragment = this.f290830d;
        w65.d dVar = bizContactInfoDialogFragment.f88639o;
        if (dVar != null) {
            dVar.a(fFloatValue);
        }
        if (fFloatValue == 1.0f) {
            w65.d dVar2 = bizContactInfoDialogFragment.f88639o;
            if (dVar2 != null) {
                dVar2.c(false, false, 0);
            }
            w65.d dVar3 = bizContactInfoDialogFragment.f88639o;
            if (dVar3 != null) {
                dVar3.b();
            }
        }
    }
}
