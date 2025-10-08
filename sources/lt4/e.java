package lt4;

/* loaded from: classes4.dex */
public abstract class e extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f300474a;

    /* renamed from: b, reason: collision with root package name */
    public final String f300475b;

    /* renamed from: c, reason: collision with root package name */
    public final l f300476c;

    public e(String column, String value, l operator) {
        kotlin.jvm.internal.o.g(column, "column");
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(operator, "operator");
        this.f300474a = column;
        this.f300475b = value;
        this.f300476c = operator;
    }

    @Override // lt4.n
    public String c() {
        return this.f300474a + ' ' + this.f300476c + " ?";
    }

    @Override // lt4.n
    public String[] e() {
        return new String[]{this.f300475b};
    }
}
