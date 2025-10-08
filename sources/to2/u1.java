package to2;

/* loaded from: classes2.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v1 f366384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var) {
        super(2);
        this.f366384d = v1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        kotlin.jvm.internal.o.g((String) obj2, "<anonymous parameter 1>");
        return Boolean.valueOf(this.f366384d.f366390b.indexOfKey(jLongValue) < 0);
    }
}
