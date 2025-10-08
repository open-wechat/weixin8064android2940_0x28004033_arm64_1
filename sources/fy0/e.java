package fy0;

import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class e extends Handler implements b {

    /* renamed from: d */
    public final m f234033d;

    /* renamed from: e */
    public final d f234034e;

    /* renamed from: f */
    public final LinkedList f234035f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Looper looper, m confettiView) {
        super(looper);
        kotlin.jvm.internal.o.g(looper, "looper");
        kotlin.jvm.internal.o.g(confettiView, "confettiView");
        this.f234033d = confettiView;
        this.f234034e = new d(new WeakReference(this));
        this.f234035f = new LinkedList();
    }

    public final void a(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        synchronized (this.f234035f) {
            Iterator it = this.f234035f.iterator();
            while (it.hasNext()) {
                ((j) ((l) it.next())).f234042e.draw(canvas);
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(msg, "msg");
        int i16 = msg.what;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    return;
                }
                synchronized (this.f234035f) {
                    this.f234035f.clear();
                }
                d dVar = this.f234034e;
                dVar.f234032d = false;
                dVar.f234030b.removeFrameCallback(dVar.f234031c);
                return;
            }
            Object obj = msg.obj;
            l lVar = obj instanceof l ? (l) obj : null;
            if (lVar == null) {
                return;
            }
            ((j) lVar).G = SystemClock.uptimeMillis();
            synchronized (this.f234035f) {
                this.f234035f.add(lVar);
            }
            d dVar2 = this.f234034e;
            if (dVar2.f234032d) {
                return;
            }
            dVar2.f234032d = true;
            dVar2.f234030b.removeFrameCallback(dVar2.f234031c);
            dVar2.f234030b.postFrameCallback(dVar2.f234031c);
            return;
        }
        Object obj2 = msg.obj;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) obj2).longValue();
        synchronized (this.f234035f) {
            Iterator it = this.f234035f.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                j jVar = (j) ((l) next);
                long j16 = jLongValue - jVar.G;
                jVar.h(j16);
                if (((ArrayList) jVar.f234044g).size() != 0 || j16 < jVar.f234048k) {
                    z16 = true;
                } else {
                    jVar.g();
                    z16 = false;
                }
                if (!z16) {
                    it.remove();
                }
            }
        }
        if (this.f234035f.isEmpty()) {
            d dVar3 = this.f234034e;
            dVar3.f234032d = false;
            dVar3.f234030b.removeFrameCallback(dVar3.f234031c);
        }
        this.f234033d.a();
    }
}
