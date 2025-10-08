package g72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f236548d;

    public e(w wVar) {
        this.f236548d = wVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        int iIntValue = ((Number) obj).intValue();
        w wVar = this.f236548d;
        boolean zF3 = ((ae2.g) wVar.H.a(ae2.g.class)).F3();
        f0 f0Var = f0.f319900a;
        if (!zF3) {
            return f0Var;
        }
        o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(b0.f293133a, new d(wVar, iIntValue, null), continuation);
        return objG == uh5.a.f373049d ? objG : f0Var;
    }
}
