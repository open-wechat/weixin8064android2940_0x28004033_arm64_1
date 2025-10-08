package ve;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public String f381192a;

    /* renamed from: b, reason: collision with root package name */
    public String f381193b;

    /* renamed from: c, reason: collision with root package name */
    public String f381194c;

    /* renamed from: d, reason: collision with root package name */
    public String f381195d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f381196e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f381197f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f381198g;

    public String toString() {
        StringBuilder sb6 = new StringBuilder("SmapsEntity(name=");
        sb6.append(this.f381192a);
        sb6.append(", permission=");
        sb6.append(this.f381195d);
        sb6.append(", virtual memory size=");
        n nVar = s.f381206c;
        kotlin.jvm.internal.o.d(this.f381196e);
        sb6.append(nVar.a(r2.intValue() * 1024));
        sb6.append(",pss=");
        kotlin.jvm.internal.o.d(this.f381197f);
        sb6.append(nVar.a(r2.intValue() * 1024));
        sb6.append(", rss=");
        kotlin.jvm.internal.o.d(this.f381198g);
        sb6.append(nVar.a(r2.intValue() * 1024));
        sb6.append(",startAddress=");
        sb6.append(this.f381193b);
        sb6.append(", endAddress=");
        sb6.append(this.f381194c);
        sb6.append(')');
        return sb6.toString();
    }
}
