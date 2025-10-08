package rd5;

import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes11.dex */
public class d implements p {
    @Override // rd5.p
    public void a(Runnable runnable, f fVar) {
        throw new RejectedExecutionException("Task " + runnable.toString() + " rejected from " + fVar.toString());
    }
}
