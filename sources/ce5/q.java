package ce5;

/* loaded from: classes11.dex */
public class q extends b {

    /* renamed from: e, reason: collision with root package name */
    public final p f23295e = new p(null);

    @Override // ce5.k
    public void a(de5.l lVar) {
        this.f23295e.f23294d.removeCallbacks(lVar);
    }

    @Override // ce5.b
    public a b() {
        return this.f23295e;
    }

    public void d() {
        this.f23295e.f23294d.removeCallbacksAndMessages(null);
    }

    @Override // ce5.k
    public String getName() {
        return "UIPool";
    }
}
