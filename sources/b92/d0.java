package b92;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class d0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f13267d;

    public d0(k0 k0Var) {
        this.f13267d = k0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ae2.a0 a0Var = (ae2.a0) obj;
        k0 k0Var = this.f13267d;
        m2.j(k0Var.f13304f, "collect sing_state: " + a0Var, null);
        if (a0Var instanceof ae2.t) {
            k0.f(k0Var, k0Var.getNoSingerWidget(), a0Var);
        } else if (a0Var instanceof ae2.v) {
            k0.f(k0Var, k0Var.getPrepareSingWidget(), a0Var);
        } else if (a0Var instanceof ae2.b0) {
            k0.a(k0Var, ((ae2.b0) a0Var).f2585a);
            k0.f(k0Var, k0Var.getSingingWidget(), a0Var);
        } else if (a0Var instanceof ae2.z) {
            k0.f(k0Var, k0Var.getFinishSingingWidget(), a0Var);
        }
        return oh5.f0.f319900a;
    }
}
