package np0;

/* loaded from: classes6.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f313157e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Float f313158f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Float f313159g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(j2 j2Var, u2 u2Var, Float f16, Float f17) {
        super(1);
        this.f313156d = j2Var;
        this.f313157e = u2Var;
        this.f313158f = f16;
        this.f313159g = f17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        j2 j2Var = this.f313156d;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : !j2Var.F;
        j2Var.F = zBooleanValue;
        if (zBooleanValue) {
            j2Var.l4(0.5f);
            j2Var.k4(0.25f);
            j2Var.m4(0.25f);
            this.f313157e.L(0.5f, this.f313158f != null ? Float.valueOf(0.25f) : null, this.f313159g != null ? Float.valueOf(0.25f) : null);
        }
        return Boolean.valueOf(j2Var.F);
    }
}
