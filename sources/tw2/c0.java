package tw2;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f367478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m0 m0Var) {
        super(0);
        this.f367478d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f367478d;
        m0Var.f367501g.m(true);
        rm0.a aVar = m0Var.f367501g.f328715g;
        if (aVar != null) {
            aVar.f346945o = true;
        }
        int i16 = m0Var.f367503i;
        int i17 = m0Var.f367504m;
        in0.h hVar = m0Var.f367502h;
        hVar.e(null, i16, i17);
        lm0.c cVarC = hVar.c();
        if (cVarC != null) {
            int i18 = m0Var.f367503i;
            int i19 = m0Var.f367504m;
            cVarC.f298751m = i18;
            cVarC.f298752n = i19;
        }
        int i26 = m0Var.f367503i;
        int i27 = m0Var.f367504m;
        w wVar = new w(i26, i27, i26, i27, 2, 1);
        wVar.f346945o = false;
        wVar.f346946p = true;
        m0Var.f367506o = wVar;
        di5.a aVar2 = m0Var.f367510s;
        if (aVar2 != null) {
            ((e0) aVar2).invoke();
        }
        return oh5.f0.f319900a;
    }
}
