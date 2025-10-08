package a1;

/* loaded from: classes12.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(s sVar) {
        super(1);
        this.f276d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object needle) {
        kotlin.jvm.internal.o.g(needle, "needle");
        s sVar = this.f276d;
        n1 n1Var = new n1(sVar);
        int iE = ((u) sVar).e();
        int i16 = 0;
        while (true) {
            if (i16 >= iE) {
                i16 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(n1Var.invoke(Integer.valueOf(i16)), needle)) {
                break;
            }
            i16++;
        }
        return Integer.valueOf(i16);
    }
}
