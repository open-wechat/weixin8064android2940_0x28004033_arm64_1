package x32;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u2;

/* loaded from: classes11.dex */
public final class b extends o0 {

    /* renamed from: e, reason: collision with root package name */
    public final HandlerThread f419799e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f419800f;

    public b() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("FinderPostWatermarkCheck", -2);
        this.f419799e = handlerThreadA;
        this.f419800f = oh5.h.a(new a(this));
        handlerThreadA.start();
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l context, Runnable block) {
        o.g(context, "context");
        o.g(block, "block");
        try {
            ((Handler) ((oh5.n) this.f419800f).getValue()).post(block);
        } catch (RejectedExecutionException e16) {
            u2.b(context, d2.a("The task was rejected", e16));
        }
    }
}
