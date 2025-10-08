package r11;

/* loaded from: classes8.dex */
public class r extends n0 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f341438h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(f0 f0Var, long j16, Boolean bool) {
        super(j16, bool);
        this.f341438h = f0Var;
    }

    @Override // r11.n0
    public Object b() {
        gt4.a aVarD = this.f341438h.d();
        return Boolean.valueOf((aVarD instanceof c0) && !(aVarD instanceof d0));
    }
}
