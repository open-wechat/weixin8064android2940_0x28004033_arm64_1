package df;

/* loaded from: classes8.dex */
public class p extends af.d {

    /* renamed from: a, reason: collision with root package name */
    public a0 f210891a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f210892b;

    public p(b bVar) {
        this.f210892b = bVar;
    }

    @Override // af.d
    public int c() {
        return this.f210892b.f298014d;
    }

    @Override // af.d
    public String d() {
        return this.f210892b.v();
    }

    @Override // af.d
    public String e() {
        return this.f210892b.w();
    }

    @Override // af.d
    public af.f g() {
        if (this.f210891a == null) {
            this.f210891a = new a0(this.f210892b);
        }
        return this.f210891a;
    }

    @Override // af.d
    public l61.n i() {
        return l61.n.LivePlayer;
    }
}
