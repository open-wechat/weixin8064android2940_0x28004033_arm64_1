package ba2;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v vVar) {
        super(1);
        this.f13836d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z52.h hVar = (z52.h) obj;
        v vVar = this.f13836d;
        vVar.G(vVar.f13873u, true);
        if (hVar != null) {
            vVar.F(hVar);
            vVar.A();
            vVar.C();
        }
        return oh5.f0.f319900a;
    }
}
