package b52;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;
import z22.z;

/* loaded from: classes.dex */
public final class f extends z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f12640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f12641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f12642f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f12643g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12644h;

    public f(h hVar, View view, di5.a aVar, int i16, int i17) {
        this.f12640d = hVar;
        this.f12641e = view;
        this.f12642f = aVar;
        this.f12643g = i16;
        this.f12644h = i17;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f12640d.getClass();
        View view = this.f12641e;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = this.f12643g;
        layoutParams.height = this.f12644h;
        view.setLayoutParams(layoutParams);
        di5.a aVar = this.f12642f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
