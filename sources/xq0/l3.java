package xq0;

/* loaded from: classes6.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f426514d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(s3 s3Var) {
        super(1);
        this.f426514d = s3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f426514d.f426699c = zBooleanValue;
        this.f426514d.f426697a.e().p(zBooleanValue);
        if (zBooleanValue) {
            po0.c0 c0Var = this.f426514d.f426698b;
            s3 s3Var = this.f426514d;
            c0Var.e(s3Var.f426700d, s3Var.f426705i, null);
            gb4.b.f237161a.f(25496, this.f426514d.a());
        } else {
            this.f426514d.f426698b.c(false, new k3(this.f426514d));
        }
        return oh5.f0.f319900a;
    }
}
