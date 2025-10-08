package a1;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(f1 f1Var) {
        super(0);
        this.f327d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        int iD = (this.f327d.d() / 30) * 30;
        return ji5.p.l(Math.max(iD - 100, 0), iD + 30 + 100);
    }
}
