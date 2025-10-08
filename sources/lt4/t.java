package lt4;

/* loaded from: classes4.dex */
public abstract class t extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f300511a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f300512b;

    /* renamed from: c, reason: collision with root package name */
    public final String f300513c;

    public t(String column, boolean z16, String likeValue) {
        kotlin.jvm.internal.o.g(column, "column");
        kotlin.jvm.internal.o.g(likeValue, "likeValue");
        this.f300511a = column;
        this.f300512b = z16;
        this.f300513c = likeValue;
    }

    @Override // lt4.n
    public String c() {
        boolean z16 = this.f300512b;
        String str = this.f300513c;
        String str2 = this.f300511a;
        if (z16) {
            return str2 + " NOT LIKE " + str;
        }
        return str2 + " LIKE " + str;
    }

    @Override // lt4.n
    public String[] e() {
        return null;
    }
}
