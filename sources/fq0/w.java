package fq0;

/* loaded from: classes12.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f232802d;

    public w(a0 a0Var) {
        this.f232802d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.f232802d;
        if (a0Var.getRecommendTitleView().isAttachedToWindow()) {
            a0Var.getRecommendTitleView().setTranslationY(a0Var.getInitTranslationY());
            a0Var.getInitTranslationY();
            float f16 = a0Var.f232693r1;
        }
    }
}
