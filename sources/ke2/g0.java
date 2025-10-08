package ke2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import wq4.iq1;

/* loaded from: classes9.dex */
public final class g0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f288864d;

    public g0(k0 k0Var) {
        this.f288864d = k0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        iq1 iq1Var = (iq1) obj;
        StringBuilder sb6 = new StringBuilder("Play list count to_sing ");
        sb6.append(iq1Var != null ? new Integer(iq1Var.f401807d) : null);
        sb6.append(" has_sung ");
        sb6.append(iq1Var != null ? new Integer(iq1Var.f401808e) : null);
        sb6.append(" self_to_sing ");
        sb6.append(iq1Var != null ? new Integer(iq1Var.f401809f) : null);
        sb6.append(" self_sung ");
        sb6.append(iq1Var != null ? new Integer(iq1Var.f401810g) : null);
        m2.j("FinderLiveRequestedPlayListPanel", sb6.toString(), null);
        int i16 = iq1Var != null ? iq1Var.f401807d : 0;
        k0 k0Var = this.f288864d;
        k0.R(k0Var, 0, i16);
        k0.R(k0Var, 1, iq1Var != null ? iq1Var.f401808e : 0);
        k0.R(k0Var, 2, (iq1Var != null ? iq1Var.f401809f : 0) + (iq1Var != null ? iq1Var.f401810g : 0));
        return oh5.f0.f319900a;
    }
}
