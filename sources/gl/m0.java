package gl;

/* loaded from: classes7.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public lt4.i f250852a;

    public final lt4.f a() {
        lt4.i0 i0Var = n0.f251104p;
        i0Var.getClass();
        lt4.i condition = this.f250852a;
        kotlin.jvm.internal.o.g(condition, "condition");
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        return new lt4.f(i0Var.c(), condition.c(), condition.e());
    }

    public final m0 b(long j16) {
        lt4.i iVar = this.f250852a;
        if (iVar != null) {
            this.f250852a = iVar.d(n0.f251105q.i(Long.valueOf(j16)));
        } else {
            this.f250852a = n0.f251105q.i(Long.valueOf(j16));
        }
        return this;
    }
}
