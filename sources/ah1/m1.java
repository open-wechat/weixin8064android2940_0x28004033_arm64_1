package ah1;

/* loaded from: classes2.dex */
public final class m1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f3425a;

    public m1(di5.p pVar) {
        this.f3425a = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (!fVar.b() && fVar.f66521b == 0) {
            fVar.f66521b = Integer.MIN_VALUE;
        }
        return (oh5.f0) this.f3425a.invoke(Integer.valueOf(fVar.f66521b), ph5.b0.c(((ug1.e) fVar.f66523d).f372785d));
    }
}
