package xu0;

import java.util.concurrent.Executor;

/* loaded from: classes14.dex */
public interface j extends Executor {
    boolean i();

    boolean isShutdown();

    void pause();

    void remove(Object obj);

    void resume();
}
