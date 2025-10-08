package qo1;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;

/* loaded from: classes10.dex */
public final class n extends o0 implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    public static int f338378g;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f338379e = oh5.h.a(m.f338377d);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f338380f = oh5.h.a(new l(this));

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((Handler) ((oh5.n) this.f338380f).getValue()).removeMessages(0);
        Object value = ((oh5.n) this.f338379e).getValue();
        o.f(value, "getValue(...)");
        ((HandlerThread) value).quit();
        m2.j("MicroMsg.MTR.MTRHandlerThreadDispatcher", "worker thread stopped", null);
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l context, Runnable block) {
        o.g(context, "context");
        o.g(block, "block");
        ((Handler) ((oh5.n) this.f338380f).getValue()).post(block);
    }
}
