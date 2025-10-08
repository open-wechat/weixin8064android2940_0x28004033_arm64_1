package ff;

/* loaded from: classes8.dex */
public class s0 extends af.d {

    /* renamed from: a, reason: collision with root package name */
    public h0 f228606a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f228607b;

    public s0(i0 i0Var) {
        this.f228607b = i0Var;
    }

    @Override // af.d
    public int c() {
        return this.f228607b.f298014d;
    }

    @Override // af.d
    public String d() {
        return this.f228607b.w();
    }

    @Override // af.d
    public String e() {
        return this.f228607b.x();
    }

    @Override // af.d
    public af.f g() {
        if (this.f228606a == null) {
            this.f228606a = new h0(this.f228607b);
        }
        return this.f228606a;
    }

    @Override // af.d
    public l61.n i() {
        return l61.n.LivePusher;
    }
}
