package androidx.compose.ui.platform;

/* loaded from: classes10.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f6427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(q2 q2Var) {
        super(1);
        this.f6427d = q2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new t0(this.f6427d);
    }
}
