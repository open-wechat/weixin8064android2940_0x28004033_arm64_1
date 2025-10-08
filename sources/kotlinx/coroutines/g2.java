package kotlinx.coroutines;

import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public abstract class g2 {
    public static final Executor a(o0 o0Var) {
        Executor executorZ;
        e2 e2Var = o0Var instanceof e2 ? (e2) o0Var : null;
        return (e2Var == null || (executorZ = e2Var.z()) == null) ? new o1(o0Var) : executorZ;
    }
}
