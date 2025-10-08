package j1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public abstract class h5 {
    public static final void a(o oVar, Object obj, di5.p block) {
        kotlin.jvm.internal.o.g(block, "block");
        y0 y0Var = (y0) oVar;
        if (y0Var.L || !kotlin.jvm.internal.o.b(y0Var.y(), obj)) {
            y0Var.g0(obj);
            r rVar = new r(block, obj);
            if (y0Var.L) {
                ((ArrayList) y0Var.K).add(rVar);
                return;
            }
            y0Var.C();
            y0Var.z();
            y0Var.G(rVar);
        }
    }
}
