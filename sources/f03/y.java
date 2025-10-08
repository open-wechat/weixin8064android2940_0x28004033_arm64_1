package f03;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f224923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(0);
        this.f224923d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f224923d;
        p0 p0Var = zVar.f224927g;
        ee1.b bVar = zVar.f224928h;
        if (bVar == null) {
            p0Var.getClass();
        } else {
            p0Var.setInputEventReceiver(bVar);
            p0Var.setVisibility(0);
        }
        ((o) zVar.f224926f).f224867a.d();
        return oh5.f0.f319900a;
    }
}
