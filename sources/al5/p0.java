package al5;

import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f4239d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(m0 m0Var) {
        super(2);
        this.f4239d = m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        th5.i iVar = (th5.i) obj2;
        th5.j key = iVar.getKey();
        th5.i iVar2 = this.f4239d.f4228e.get(key);
        int i16 = q2.K0;
        if (key != p2.f293217d) {
            return Integer.valueOf(iVar != iVar2 ? Integer.MIN_VALUE : iIntValue + 1);
        }
        q2 q2Var = (q2) iVar2;
        q2 parent = (q2) iVar;
        while (true) {
            if (parent != null) {
                if (parent == q2Var || !(parent instanceof kotlinx.coroutines.internal.h0)) {
                    break;
                }
                kotlinx.coroutines.w wVarI = ((kotlinx.coroutines.internal.h0) parent).I();
                parent = wVarI != null ? wVarI.getParent() : null;
            } else {
                parent = null;
                break;
            }
        }
        if (parent == q2Var) {
            if (q2Var != null) {
                iIntValue++;
            }
            return Integer.valueOf(iIntValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + q2Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
