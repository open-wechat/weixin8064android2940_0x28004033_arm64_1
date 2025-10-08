package d15;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes4.dex */
public abstract class h implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public v f207505d;

    public void a(Animator animation, v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
    }

    public void b(v performer) {
        kotlin.jvm.internal.o.g(performer, "performer");
    }

    public void c(Animator animation, v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
    }

    public void d(float f16, Rect clipRect, Rect canvasRect, v performer) {
        kotlin.jvm.internal.o.g(clipRect, "clipRect");
        kotlin.jvm.internal.o.g(canvasRect, "canvasRect");
        kotlin.jvm.internal.o.g(performer, "performer");
    }

    public void e(Context context, boolean z16, v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
    }

    public void f() {
    }

    public void g(Context context, v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        this.f207505d = performer;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f207505d != null) {
            return;
        }
        kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_PERFORMER);
        throw null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        v vVar = this.f207505d;
        if (vVar != null) {
            a(animation, vVar);
        } else {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_PERFORMER);
            throw null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f207505d != null) {
            return;
        }
        kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_PERFORMER);
        throw null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        v vVar = this.f207505d;
        if (vVar != null) {
            c(animation, vVar);
        } else {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_PERFORMER);
            throw null;
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f207505d != null) {
            return;
        }
        kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_PERFORMER);
        throw null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation, z16);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation, boolean z16) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation, z16);
    }
}
