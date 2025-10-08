package v0;

import com.tencent.wcdb.core.Database;

/* loaded from: classes12.dex */
public final class a4 implements q3 {

    /* renamed from: a, reason: collision with root package name */
    public final w3 f377364a;

    /* renamed from: b, reason: collision with root package name */
    public final i1 f377365b;

    /* renamed from: c, reason: collision with root package name */
    public final long f377366c;

    /* renamed from: d, reason: collision with root package name */
    public final long f377367d;

    public a4(w3 w3Var, i1 i1Var, long j16, kotlin.jvm.internal.i iVar) {
        this.f377364a = w3Var;
        this.f377365b = i1Var;
        this.f377366c = (w3Var.c() + w3Var.d()) * 1000000;
        this.f377367d = j16 * 1000000;
    }

    @Override // v0.q3
    public boolean a() {
        return true;
    }

    @Override // v0.q3
    public v b(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        f(initialValue, targetValue, initialVelocity);
        return e(Database.DictDefaultMatchValue, initialValue, targetValue, initialVelocity);
    }

    @Override // v0.q3
    public v e(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        w3 w3Var = this.f377364a;
        long jH = h(j16);
        long j17 = this.f377367d;
        long j18 = j16 + j17;
        long j19 = this.f377366c;
        return w3Var.e(jH, initialValue, targetValue, j18 > j19 ? e(j19 - j17, initialValue, initialVelocity, targetValue) : initialVelocity);
    }

    @Override // v0.q3
    public long f(v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        return Database.DictDefaultMatchValue;
    }

    @Override // v0.q3
    public v g(long j16, v initialValue, v targetValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(targetValue, "targetValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        w3 w3Var = this.f377364a;
        long jH = h(j16);
        long j17 = this.f377367d;
        long j18 = j16 + j17;
        long j19 = this.f377366c;
        return w3Var.g(jH, initialValue, targetValue, j18 > j19 ? e(j19 - j17, initialValue, initialVelocity, targetValue) : initialVelocity);
    }

    public final long h(long j16) {
        long j17 = this.f377367d;
        if (j16 + j17 <= 0) {
            return 0L;
        }
        long j18 = j16 + j17;
        long j19 = this.f377366c;
        long j26 = j18 / j19;
        return (this.f377365b == i1.Restart || j26 % ((long) 2) == 0) ? j18 - (j26 * j19) : ((j26 + 1) * j19) - j18;
    }
}
