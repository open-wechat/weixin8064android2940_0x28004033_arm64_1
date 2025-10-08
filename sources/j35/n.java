package j35;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f276560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar) {
        super(1);
        this.f276560d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.m)) {
            x25.m mVar = (x25.m) dVar;
            t tVar = this.f276560d;
            LifecycleScope lifecycleScopeB3 = tVar.B3();
            if (lifecycleScopeB3 != null) {
                us4.i.d(lifecycleScopeB3, null, new m(tVar, mVar, null), 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
