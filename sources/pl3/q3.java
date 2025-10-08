package pl3;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes10.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r3 f328292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(r3 r3Var) {
        super(1);
        this.f328292d = r3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ol3.b state = (ol3.b) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof ol3.e)) {
            ol3.e eVar = (ol3.e) dVar;
            r3 r3Var = this.f328292d;
            kotlinx.coroutines.q2 q2Var = r3Var.f328299d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            LifecycleScope lifecycleScopeB3 = r3Var.B3();
            r3Var.f328299d = lifecycleScopeB3 != null ? us4.i.d(lifecycleScopeB3, null, new p3(eVar, r3Var, null), 1, null) : null;
        }
        return oh5.f0.f319900a;
    }
}
