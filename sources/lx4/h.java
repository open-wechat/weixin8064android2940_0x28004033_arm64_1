package lx4;

import bv4.n0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import di5.l;
import ds2.b0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import x25.l0;
import x25.m;

/* loaded from: classes.dex */
public final class h extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ i f301304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f301304d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        ((b0) n0.c(b0.class)).getClass();
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof m)) {
            m mVar = (m) dVar;
            i iVar = this.f301304d;
            LifecycleScope lifecycleScopeB3 = iVar.B3();
            if (lifecycleScopeB3 != null) {
                us4.i.d(lifecycleScopeB3, null, new d(iVar, mVar, null), 1, null);
            }
            LifecycleScope lifecycleScopeB32 = iVar.B3();
            if (lifecycleScopeB32 != null) {
                us4.i.d(lifecycleScopeB32, null, new g(iVar, mVar, state, null), 1, null);
            }
        }
        return f0.f319900a;
    }
}
