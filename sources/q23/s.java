package q23;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332645e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(b1 b1Var, int i16) {
        super(0);
        this.f332644d = b1Var;
        this.f332645e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        b1 b1Var = this.f332644d;
        b1Var.G = true;
        b1Var.onDestroy(this.f332645e);
        return oh5.f0.f319900a;
    }
}
