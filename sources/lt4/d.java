package lt4;

/* loaded from: classes.dex */
public class d implements o {

    /* renamed from: a, reason: collision with root package name */
    public final String f300460a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f300461b;

    public d(String column, boolean z16) {
        kotlin.jvm.internal.o.g(column, "column");
        this.f300460a = column;
        this.f300461b = z16;
    }

    @Override // lt4.n
    public String c() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f300460a);
        sb6.append(this.f300461b ? "" : " DESC");
        return sb6.toString();
    }
}
