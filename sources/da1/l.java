package da1;

import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class l implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Objects.requireNonNull(runnable);
        runnable.run();
    }

    public String toString() {
        return "ImmediateExecutor@" + hashCode();
    }
}
