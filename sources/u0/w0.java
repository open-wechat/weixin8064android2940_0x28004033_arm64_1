package u0;

/* loaded from: classes12.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a1 f368673d;

    /* renamed from: e */
    public final /* synthetic */ long f368674e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(a1 a1Var, long j16) {
        super(1);
        this.f368673d = a1Var;
        this.f368674e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16;
        long j17;
        d0 it = (d0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        a1 a1Var = this.f368673d;
        a1Var.getClass();
        r rVar = (r) a1Var.f368554f.getValue();
        long j18 = this.f368674e;
        if (rVar != null) {
            j16 = ((i3.q) rVar.f368654b.invoke(new i3.q(j18))).f266512a;
        } else {
            j16 = j18;
        }
        r rVar2 = (r) a1Var.f368555g.getValue();
        if (rVar2 != null) {
            j17 = ((i3.q) rVar2.f368654b.invoke(new i3.q(j18))).f266512a;
        } else {
            j17 = j18;
        }
        int iOrdinal = it.ordinal();
        if (iOrdinal == 0) {
            j18 = j16;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            j18 = j17;
        }
        return new i3.q(j18);
    }
}
