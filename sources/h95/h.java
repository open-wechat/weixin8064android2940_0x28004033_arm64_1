package h95;

import android.os.Handler;
import android.os.HandlerThread;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import java.io.Closeable;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import oh5.n;
import th5.l;

/* loaded from: classes10.dex */
public final class h extends o0 implements Closeable {

    /* renamed from: h, reason: collision with root package name */
    public static int f260212h;

    /* renamed from: e, reason: collision with root package name */
    public final int f260213e = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_voip_ilink_usesafequit, 0);

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f260214f = oh5.h.a(g.f260211d);

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f260215g = oh5.h.a(new f(this));

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        oh5.g gVar = this.f260214f;
        int i16 = this.f260213e;
        if (i16 == 0) {
            ((Handler) ((n) this.f260215g).getValue()).removeMessages(0);
            Object value = ((n) gVar).getValue();
            o.f(value, "getValue(...)");
            ((HandlerThread) value).quit();
        } else {
            Object value2 = ((n) gVar).getValue();
            o.f(value2, "getValue(...)");
            ((HandlerThread) value2).quitSafely();
        }
        m2.j("MicroMsg.MTR.MTRHandlerThreadDispatcher", "worker thread stopped, safeQuit: " + i16, null);
    }

    @Override // kotlinx.coroutines.o0
    public void t(l context, Runnable block) {
        o.g(context, "context");
        o.g(block, "block");
        ((Handler) ((n) this.f260215g).getValue()).post(block);
    }
}
