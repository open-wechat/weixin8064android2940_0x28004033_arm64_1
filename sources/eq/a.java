package eq;

/* loaded from: classes10.dex */
public abstract class a implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final c65.b f223032d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f223033e = true;

    public a(c65.b bVar) {
        this.f223032d = bVar;
        if (bVar != null) {
            bVar.keep(this);
        }
    }

    @Override // c65.a
    public void dead() {
        this.f223033e = false;
    }
}
