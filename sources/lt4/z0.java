package lt4;

/* loaded from: classes.dex */
public abstract class z0 implements n {

    /* renamed from: a, reason: collision with root package name */
    public final String f300524a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f300525b;

    public z0(String sql, String[] strArr) {
        kotlin.jvm.internal.o.g(sql, "sql");
        this.f300524a = sql;
        this.f300525b = strArr;
    }

    @Override // lt4.n
    public String c() {
        return this.f300524a;
    }

    @Override // lt4.n
    public String[] e() {
        return this.f300525b;
    }

    public String toString() {
        return "sql=" + this.f300524a + " params=" + this.f300525b;
    }
}
