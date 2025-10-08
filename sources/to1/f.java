package to1;

import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import oh5.n;

/* loaded from: classes13.dex */
public final class f extends o0 implements Closeable {

    /* renamed from: e */
    public qo1.f f366153e;

    /* renamed from: f */
    public Thread f366154f;

    /* renamed from: g */
    public final LinkedBlockingQueue f366155g = new LinkedBlockingQueue();

    /* renamed from: h */
    public final LinkedBlockingDeque f366156h = new LinkedBlockingDeque();

    /* renamed from: i */
    public final ArrayList f366157i = new ArrayList();

    public final void A(qo1.f fVar, Runnable runnable) {
        if (fVar == null || o.b((HandlerThread) ((n) fVar.f338359c).getValue(), Thread.currentThread())) {
            runnable.run();
            return;
        }
        Handler handler = fVar.f338358b ? (Handler) ((n) fVar.f338360d).getValue() : null;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.GLDispatcher", "close", null);
        Iterator it = this.f366157i.iterator();
        while (it.hasNext()) {
            ((qo1.a) it.next()).f338347h = false;
        }
        this.f366155g.clear();
        this.f366156h.clear();
        Thread thread = this.f366154f;
        if (thread != null) {
            thread.interrupt();
        }
        this.f366154f = null;
        qo1.f fVar = this.f366153e;
        if (fVar != null) {
            ((Handler) ((n) fVar.f338360d).getValue()).post(new qo1.c(fVar));
            ((HandlerThread) ((n) fVar.f338359c).getValue()).quitSafely();
        }
        this.f366153e = null;
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l context, Runnable block) {
        um0.h hVar;
        EGLContext eGLContext;
        o.g(context, "context");
        o.g(block, "block");
        m mVar = (m) context.get(m.f366161e);
        k kVar = mVar != null ? mVar.f366163d : null;
        if (kVar instanceof g) {
            A(this.f366153e, block);
            return;
        }
        if (kVar instanceof i) {
            A(this.f366153e, new a(kVar, this, block));
            return;
        }
        if (kVar instanceof j) {
            if (this.f366154f == null) {
                A(this.f366153e, new c(this));
            }
            this.f366156h.offer(block);
            return;
        }
        if (kVar instanceof h) {
            A(this.f366153e, block);
            return;
        }
        ArrayList arrayList = this.f366157i;
        boolean zIsEmpty = arrayList.isEmpty();
        LinkedBlockingQueue linkedBlockingQueue = this.f366155g;
        if (zIsEmpty || (linkedBlockingQueue.size() > arrayList.size() && arrayList.size() < 5)) {
            qo1.f fVar = this.f366153e;
            if (fVar == null || (hVar = fVar.f338361e) == null || (eGLContext = hVar.f374258c) == null) {
                m2.e("MicroMsg.MTR.GLDispatcher", "main gl context is null", null);
                return;
            } else {
                qo1.a aVar = new qo1.a(linkedBlockingQueue, eGLContext, new d(arrayList), 10000L);
                arrayList.add(aVar);
                z(aVar);
            }
        }
        linkedBlockingQueue.offer(block);
    }

    public final Thread z(qo1.a aVar) {
        m2.j("MicroMsg.MTR.GLDispatcher", "runGlEnvironmentRunnable " + aVar.f338349m, null);
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(aVar.f338349m, -4);
        handlerThreadA.start();
        new Handler(handlerThreadA.getLooper()).post(new e(aVar, handlerThreadA));
        return handlerThreadA;
    }
}
