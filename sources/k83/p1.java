package k83;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class p1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f287552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f287553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f287554f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f287555g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f287556h;

    public p1(u1 u1Var, Bitmap bitmap, int i16, int i17, String str) {
        this.f287552d = u1Var;
        this.f287553e = bitmap;
        this.f287554f = i16;
        this.f287555g = i17;
        this.f287556h = str;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        u1 u1Var = this.f287552d;
        ImageView imageView = u1Var.f287631f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = u1Var.f287627b;
        if (textView != null) {
            textView.setVisibility(0);
        }
        u1Var.f287646u = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Bitmap bitmap = this.f287553e;
        u1 u1Var = this.f287552d;
        u1Var.d(bitmap, this.f287554f, this.f287555g);
        TextView textView = u1Var.f287627b;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (textView != null) {
            textView.setTextSize(1, 10.0f);
        }
        String str = this.f287556h;
        if (textView != null) {
            textView.setText(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).S0());
        }
        u1Var.g(str);
        u1Var.f287641p = str;
        u1Var.f287646u = true;
    }
}
