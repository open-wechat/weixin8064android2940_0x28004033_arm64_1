package g05;

import d05.s0;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ k f234772d;

    /* renamed from: e */
    public final /* synthetic */ h2 f234773e;

    public j(k kVar, h2 h2Var) {
        this.f234772d = kVar;
        this.f234773e = h2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        s0 s0Var = (s0) obj;
        k kVar = this.f234772d;
        di5.l lVar = kVar.f234775c;
        if (lVar != null) {
            lVar.invoke(s0Var);
        }
        p pVar = kVar.f234774b;
        if (pVar != null) {
            l lVar2 = kVar.f234768a;
            Object obj2 = lVar2.f234776a.get(0);
            o.e(obj2, "null cannot be cast to non-null type S1 of com.tencent.mm.ui.component.support.StateTransform.StateBuilder2.bindFlow$lambda$0");
            Object obj3 = lVar2.f234776a.get(1);
            o.e(obj3, "null cannot be cast to non-null type S2 of com.tencent.mm.ui.component.support.StateTransform.StateBuilder2.bindFlow$lambda$0");
            Object objInvoke = pVar.invoke((s0) obj2, (s0) obj3);
            if (objInvoke != null) {
                this.f234773e.e(objInvoke);
            }
        }
        return f0.f319900a;
    }
}
