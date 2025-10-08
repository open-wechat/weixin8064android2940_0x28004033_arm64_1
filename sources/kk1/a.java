package kk1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizContactInfoDialogFragment f290828d;

    public a(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        this.f290828d = bizContactInfoDialogFragment;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        w65.d dVar = this.f290828d.f88639o;
        if (dVar != null) {
            dVar.a(1.0f - fFloatValue);
        }
    }
}
