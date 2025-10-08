package j1;

import java.util.ArrayList;
import java.util.Set;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f275823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(a4 a4Var) {
        super(2);
        this.f275823d = a4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        kotlinx.coroutines.q qVarS;
        Set changed = (Set) obj;
        kotlin.jvm.internal.o.g(changed, "changed");
        kotlin.jvm.internal.o.g((t1.m) obj2, "<anonymous parameter 1>");
        a4 a4Var = this.f275823d;
        synchronized (a4Var.f275537d) {
            if (((n3) ((kotlinx.coroutines.flow.g3) a4Var.f275548o).getValue()).compareTo(n3.Idle) >= 0) {
                ((ArrayList) a4Var.f275541h).add(changed);
                qVarS = a4Var.s();
            } else {
                qVarS = null;
            }
        }
        if (qVarS != null) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVarS).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
        return oh5.f0.f319900a;
    }
}
