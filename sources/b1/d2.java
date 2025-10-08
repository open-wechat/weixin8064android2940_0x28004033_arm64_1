package b1;

/* loaded from: classes12.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f10633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(q qVar) {
        super(1);
        this.f10633d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object needle) {
        kotlin.jvm.internal.o.g(needle, "needle");
        q qVar = this.f10633d;
        c2 c2Var = new c2(qVar);
        int iE = ((s) qVar).e();
        int i16 = 0;
        while (true) {
            if (i16 >= iE) {
                i16 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(c2Var.invoke(Integer.valueOf(i16)), needle)) {
                break;
            }
            i16++;
        }
        return Integer.valueOf(i16);
    }
}
