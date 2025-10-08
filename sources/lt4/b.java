package lt4;

/* loaded from: classes4.dex */
public abstract class b extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f300447a;

    /* renamed from: b, reason: collision with root package name */
    public final int f300448b;

    /* renamed from: c, reason: collision with root package name */
    public final j f300449c;

    /* renamed from: d, reason: collision with root package name */
    public final int f300450d;

    /* renamed from: e, reason: collision with root package name */
    public final l f300451e;

    public b(String column, int i16, j bitOperation, int i17, l operator) {
        kotlin.jvm.internal.o.g(column, "column");
        kotlin.jvm.internal.o.g(bitOperation, "bitOperation");
        kotlin.jvm.internal.o.g(operator, "operator");
        this.f300447a = column;
        this.f300448b = i16;
        this.f300449c = bitOperation;
        this.f300450d = i17;
        this.f300451e = operator;
    }

    @Override // lt4.n
    public String c() {
        return "(" + this.f300447a + ' ' + this.f300449c + ' ' + this.f300448b + ") " + this.f300451e + ' ' + this.f300450d;
    }
}
