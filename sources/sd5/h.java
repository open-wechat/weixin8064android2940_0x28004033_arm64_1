package sd5;

import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u2;
import th5.l;

/* loaded from: classes11.dex */
public abstract class h extends o0 {

    /* renamed from: e, reason: collision with root package name */
    public final o0 f354964e = c.f354956a;

    public h(i iVar) {
    }

    public abstract void execute(Runnable runnable);

    @Override // kotlinx.coroutines.o0
    public void t(l context, Runnable block) {
        o.h(context, "context");
        o.h(block, "block");
        try {
            f fVar = (f) context.get(f.f354960e);
            execute(new g(block, fVar != null ? fVar.f354961d : true));
        } catch (RejectedExecutionException e16) {
            u2.b(context, d2.a("The task was rejected", e16));
            o0 o0Var = this.f354964e;
            if (o0Var != null) {
                o0Var.t(context, block);
            }
        }
    }
}
