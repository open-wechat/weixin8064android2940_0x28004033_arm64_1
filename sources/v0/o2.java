package v0;

/* loaded from: classes12.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f377555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f377556e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(k2 k2Var, b2 b2Var) {
        super(1);
        this.f377555d = k2Var;
        this.f377556e = b2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.a2 DisposableEffect = (j1.a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        return new n2(this.f377555d, this.f377556e);
    }
}
