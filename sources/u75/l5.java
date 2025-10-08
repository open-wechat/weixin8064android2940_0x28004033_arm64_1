package u75;

/* loaded from: classes13.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f371043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371044e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(o6 o6Var, int i16) {
        super(0);
        this.f371043d = o6Var;
        this.f371044e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        o6 o6Var = this.f371043d;
        o6Var.getClass();
        int i16 = this.f371044e;
        if (i16 == 2) {
            t2.f371180d.p(false);
            j85.f fVar = t2.f371184h;
            if (fVar != null) {
                fVar.A((int) 0);
            }
        }
        o6Var.c(new w5(i16));
        return oh5.f0.f319900a;
    }
}
