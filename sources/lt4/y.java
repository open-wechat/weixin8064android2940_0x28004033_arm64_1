package lt4;

/* loaded from: classes.dex */
public abstract class y extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f300523a;

    public y(String column) {
        kotlin.jvm.internal.o.g(column, "column");
        this.f300523a = column;
    }

    @Override // lt4.n
    public String c() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f300523a;
        sb6.append(str);
        sb6.append(" is null OR ");
        sb6.append(str);
        sb6.append(" = ''");
        return sb6.toString();
    }

    @Override // lt4.n
    public String[] e() {
        return null;
    }
}
