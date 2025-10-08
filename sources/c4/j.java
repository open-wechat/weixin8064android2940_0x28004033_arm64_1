package c4;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes11.dex */
public class j implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f19474d;

    public j(Handler handler) {
        handler.getClass();
        this.f19474d = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.getClass();
        Handler handler = this.f19474d;
        if (handler.post(runnable)) {
            return;
        }
        throw new RejectedExecutionException(handler + " is shutting down");
    }
}
