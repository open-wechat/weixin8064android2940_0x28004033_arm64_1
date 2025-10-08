package q92;

import b92.k1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f333909d;

    public g(l lVar) {
        this.f333909d = lVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        k1 k1Var;
        ae2.a0 a0Var = (ae2.a0) obj;
        l lVar = this.f333909d;
        m2.j(lVar.f333925f, "collect sing_state: " + a0Var, null);
        if (a0Var != null && (k1Var = lVar.f333928i) != null) {
            k1Var.c(a0Var);
        }
        return oh5.f0.f319900a;
    }
}
