package i45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f266938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(1);
        this.f266938d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.m)) {
            x25.m mVar = (x25.m) dVar;
            t tVar = this.f266938d;
            LifecycleScope lifecycleScopeB3 = tVar.B3();
            if (lifecycleScopeB3 != null) {
                us4.i.d(lifecycleScopeB3, null, new r(tVar, mVar, null), 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
