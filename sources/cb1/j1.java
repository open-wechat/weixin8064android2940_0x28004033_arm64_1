package cb1;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Animator f21575d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(Animator animator) {
        super(1);
        this.f21575d = animator;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        lifecycle.c(new i1(this.f21575d));
        return oh5.f0.f319900a;
    }
}
