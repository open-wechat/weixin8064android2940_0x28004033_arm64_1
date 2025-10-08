package rg2;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(z1 z1Var) {
        super(0);
        this.f345685d = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        z1 z1Var = this.f345685d;
        int i16 = 0;
        if (wk5.n0.A(z1Var.R, "messageNotify", false, 2, null)) {
            i16 = 1;
        } else {
            String str = z1Var.R;
            if (kotlin.jvm.internal.o.b(str, "closeGuidePreload")) {
                i16 = 3;
            } else if (kotlin.jvm.internal.o.b(str, "liveEndPage")) {
                i16 = 2;
            }
        }
        return Integer.valueOf(i16);
    }
}
