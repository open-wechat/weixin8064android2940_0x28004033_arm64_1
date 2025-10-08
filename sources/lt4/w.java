package lt4;

/* loaded from: classes.dex */
public abstract class w extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f300521a;

    public w(String column) {
        kotlin.jvm.internal.o.g(column, "column");
        this.f300521a = column;
    }

    @Override // lt4.n
    public String c() {
        return "trim(" + this.f300521a + ") != ''";
    }

    @Override // lt4.n
    public String[] e() {
        return null;
    }
}
