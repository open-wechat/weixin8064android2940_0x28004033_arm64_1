package rq2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Executor;
import rd5.t0;

/* loaded from: classes.dex */
public final class u implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public static final u f348614d = new u();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((t0) t0.f344539d).h(runnable, "IFlutterEngineService.serial");
        m2.o("MicroMsg.CachedFlutterEngines", "post background task:" + runnable.hashCode(), new Object[0]);
    }
}
