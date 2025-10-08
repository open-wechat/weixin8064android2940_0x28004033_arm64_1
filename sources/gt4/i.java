package gt4;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: a */
    public c f255836a;

    /* renamed from: b */
    public i f255837b;

    /* renamed from: c */
    public boolean f255838c;

    public i(j jVar, d dVar) {
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("state=");
        sb6.append(this.f255836a.getName());
        sb6.append(",active=");
        sb6.append(this.f255838c);
        sb6.append(",parent=");
        i iVar = this.f255837b;
        sb6.append(iVar == null ? "null" : iVar.f255836a.getName());
        return sb6.toString();
    }
}
