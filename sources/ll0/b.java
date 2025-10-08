package ll0;

import com.tencent.matrix.lifecycle.q;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes11.dex */
public final class b extends rd5.f {
    public b(LinkedBlockingQueue linkedBlockingQueue, rd5.d dVar) {
        super("matrix_x", 0, 20, linkedBlockingQueue, dVar);
    }

    @Override // rd5.f, java.util.concurrent.Executor
    public void execute(Runnable runnable) throws Throwable {
        e eVar;
        if (runnable != null) {
            q qVar = f.f298676a;
            eVar = new e(runnable);
        } else {
            eVar = null;
        }
        super.execute(eVar);
    }
}
