package j35;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f276552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(t tVar) {
        super(1);
        this.f276552d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            state.f419620y = true;
            t tVar = this.f276552d;
            String str = (String) ((oh5.n) tVar.f276575f).getValue();
            kotlin.jvm.internal.o.f(str, "access$getSelectShowHeadDisplay(...)");
            state.f419621z = str;
            String str2 = (String) ((oh5.n) tVar.f276574e).getValue();
            kotlin.jvm.internal.o.f(str2, "access$getChatroomSessionWord(...)");
            state.A = str2;
            state.f419611p.addAll((HashSet) ((oh5.n) tVar.f276579m).getValue());
        }
        return oh5.f0.f319900a;
    }
}
