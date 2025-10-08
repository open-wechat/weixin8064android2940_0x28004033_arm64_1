package wi5;

/* loaded from: classes14.dex */
public class n implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f392383d;

    public n(o oVar) {
        this.f392383d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("Scope for type parameter ");
        o oVar = this.f392383d;
        sb6.append(oVar.f392387d.h());
        return dk5.h0.f212224c.a(sb6.toString(), oVar.f392388e.getUpperBounds());
    }
}
