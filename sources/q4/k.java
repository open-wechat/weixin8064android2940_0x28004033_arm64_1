package q4;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final o f332907a;

    /* renamed from: b, reason: collision with root package name */
    public final p f332908b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f332909c = true;

    public k(o oVar, p pVar) {
        this.f332907a = oVar;
        this.f332908b = pVar;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f332907a);
        sb6.append(" ");
        sb6.append(!this.f332909c ? "+>" : "->");
        sb6.append(" ");
        sb6.append(this.f332908b);
        return sb6.toString();
    }
}
