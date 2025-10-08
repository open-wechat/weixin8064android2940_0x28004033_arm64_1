package j55;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class s implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ CropLayout f277392d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.e0 f277393e;

    public s(CropLayout cropLayout, kotlin.jvm.internal.e0 e0Var) {
        this.f277392d = cropLayout;
        this.f277393e = e0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        kotlin.jvm.internal.e0 e0Var = this.f277393e;
        CropLayout.e(this.f277392d, fFloatValue - e0Var.f292774d);
        e0Var.f292774d = fFloatValue;
    }
}
