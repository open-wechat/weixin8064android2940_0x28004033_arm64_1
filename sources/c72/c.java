package c72;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f20017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f20018e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f20019f;

    public c(x xVar, float f16, float f17) {
        this.f20017d = xVar;
        this.f20018e = f16;
        this.f20019f = f17;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j(this.f20017d.f20174m, "modifyPluginAlpha fromAlpha:" + this.f20018e + " toAlpha:" + this.f20019f + " onAnimationEnd", null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j(this.f20017d.f20174m, "modifyPluginAlpha fromAlpha:" + this.f20018e + " toAlpha:" + this.f20019f + " onAnimationStart", null);
    }
}
