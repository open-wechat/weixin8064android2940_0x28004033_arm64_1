package lt4;

/* loaded from: classes4.dex */
public abstract class c extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f300453a;

    /* renamed from: b, reason: collision with root package name */
    public final String f300454b;

    /* renamed from: c, reason: collision with root package name */
    public final l f300455c;

    public c(String column1, String column2, l operator) {
        kotlin.jvm.internal.o.g(column1, "column1");
        kotlin.jvm.internal.o.g(column2, "column2");
        kotlin.jvm.internal.o.g(operator, "operator");
        this.f300453a = column1;
        this.f300454b = column2;
        this.f300455c = operator;
    }

    @Override // lt4.n
    public String c() {
        return this.f300453a + ' ' + this.f300455c + ' ' + this.f300454b;
    }

    @Override // lt4.n
    public String[] e() {
        return null;
    }
}
