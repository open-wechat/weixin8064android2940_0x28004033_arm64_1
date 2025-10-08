package cc2;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(boolean z16, p8 p8Var) {
        super(0);
        this.f22808d = z16;
        this.f22809e = p8Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(!this.f22808d && ah0.v.y(((zd2.v0) this.f22809e.c(zd2.v0.class)).f444195p, 64));
    }
}
