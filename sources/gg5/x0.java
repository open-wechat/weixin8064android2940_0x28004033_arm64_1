package gg5;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* loaded from: classes6.dex */
public class x0 extends FutureTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f247089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(v0 v0Var, Callable callable) {
        super(callable);
        this.f247089d = v0Var;
    }

    @Override // java.util.concurrent.FutureTask
    public void done() throws ExecutionException, InterruptedException {
        v0 v0Var = this.f247089d;
        try {
            Object obj = get();
            if (v0Var.f247082e.get()) {
                return;
            }
            fe5.c.b(new v0$$a(v0Var, obj));
        } catch (InterruptedException e16) {
            w3.g("XWebAsyncTask", e16.toString());
        } catch (CancellationException unused) {
            if (v0Var.f247082e.get()) {
                return;
            }
            fe5.c.b(new v0$$a(v0Var, null));
        } catch (ExecutionException e17) {
            throw new RuntimeException("An error occurred while executing doInBackground()", e17.getCause());
        }
    }
}
