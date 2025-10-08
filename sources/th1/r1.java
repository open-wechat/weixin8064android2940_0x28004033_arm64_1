package th1;

/* loaded from: classes7.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f364529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(di5.l lVar) {
        super(1);
        this.f364529d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        di5.l lVar = this.f364529d;
        if (dVar != null && (dVar instanceof a)) {
            lVar.invoke(state);
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof g2)) {
            lVar.invoke(state);
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof f2)) {
            lVar.invoke(state);
        }
        return oh5.f0.f319900a;
    }
}
