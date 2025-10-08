package u5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes11.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e6.m f369976d;

    /* renamed from: e */
    public final /* synthetic */ String f369977e;

    /* renamed from: f */
    public final /* synthetic */ a0 f369978f;

    public y(a0 a0Var, e6.m mVar, String str) {
        this.f369978f = a0Var;
        this.f369976d = mVar;
        this.f369977e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f369977e;
        a0 a0Var = this.f369978f;
        try {
            try {
                t5.y yVar = (t5.y) this.f369976d.get();
                if (yVar == null) {
                    t5.a0.c().b(a0.f369901z, String.format("%s returned a null result. Treating it as a failure.", a0Var.f369906h.f19744c), new Throwable[0]);
                } else {
                    t5.a0.c().a(a0.f369901z, String.format("%s returned a %s result.", a0Var.f369906h.f19744c, yVar), new Throwable[0]);
                    a0Var.f369909n = yVar;
                }
            } catch (InterruptedException e16) {
                e = e16;
                t5.a0.c().b(a0.f369901z, String.format("%s failed because it threw an exception/error", str), e);
            } catch (CancellationException e17) {
                t5.a0.c().d(a0.f369901z, String.format("%s was cancelled", str), e17);
            } catch (ExecutionException e18) {
                e = e18;
                t5.a0.c().b(a0.f369901z, String.format("%s failed because it threw an exception/error", str), e);
            }
        } finally {
            a0Var.c();
        }
    }
}
