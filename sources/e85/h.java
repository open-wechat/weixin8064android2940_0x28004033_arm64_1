package e85;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.Closeable;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import oh5.n;
import th5.l;

/* loaded from: classes10.dex */
public final class h extends o0 implements Closeable {

    /* renamed from: h, reason: collision with root package name */
    public static int f219810h;

    /* renamed from: e, reason: collision with root package name */
    public final int f219811e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f219812f = oh5.h.a(g.f219809d);

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f219813g = oh5.h.a(new f(this));

    public h(int i16) {
        this.f219811e = i16;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        oh5.g gVar = this.f219812f;
        int i16 = this.f219811e;
        if (i16 == 0) {
            ((Handler) ((n) this.f219813g).getValue()).removeMessages(0);
            ((HandlerThread) ((n) gVar).getValue()).quit();
        } else {
            ((HandlerThread) ((n) gVar).getValue()).quitSafely();
        }
        n85.c.f309425a.i("MicroMsg.MTR.MTRHandlerThreadDispatcher", "worker thread stopped, safeQuit: " + i16, new Object[0]);
    }

    @Override // kotlinx.coroutines.o0
    public void t(l context, Runnable block) {
        o.g(context, "context");
        o.g(block, "block");
        ((Handler) ((n) this.f219813g).getValue()).post(block);
    }
}
