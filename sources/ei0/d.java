package ei0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wm0.o f221389d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(wm0.o oVar) {
        super(0);
        this.f221389d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        wm0.o oVar = this.f221389d;
        if (oVar != null) {
            ((wm0.b) oVar).H();
        }
        if (oVar != null) {
            oVar.release();
        }
        return oh5.f0.f319900a;
    }
}
