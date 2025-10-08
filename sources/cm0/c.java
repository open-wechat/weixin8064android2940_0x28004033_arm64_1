package cm0;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes13.dex */
public abstract class c implements ql0.c {

    /* renamed from: d */
    public final boolean f25042d;

    /* renamed from: e */
    public final List f25043e;

    /* renamed from: f */
    public final HandlerThread f25044f;

    /* renamed from: g */
    public final x0 f25045g;

    /* renamed from: h */
    public um0.h f25046h;

    /* renamed from: i */
    public final Object f25047i;

    public c(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        this.f25042d = z16;
        this.f25043e = Collections.synchronizedList(new ArrayList());
        this.f25047i = new Object();
        if (z16) {
            int i17 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("Heavy-GLThread", -2);
            handlerThreadA.start();
            this.f25045g = y0.a(yk5.e.b(new Handler(handlerThreadA.getLooper()), null, 1, null));
            this.f25044f = handlerThreadA;
        }
    }

    public final void b() {
        synchronized (this.f25047i) {
            List todoList = this.f25043e;
            kotlin.jvm.internal.o.f(todoList, "todoList");
            if (!todoList.isEmpty()) {
                List todoList2 = this.f25043e;
                kotlin.jvm.internal.o.f(todoList2, "todoList");
                Iterator it = todoList2.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                this.f25043e.clear();
            }
        }
    }

    public final q2 c(boolean z16, Runnable runnable) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        if (this.f25045g != null) {
            HandlerThread handlerThread = this.f25044f;
            boolean z17 = false;
            if (handlerThread != null && handlerThread.isAlive()) {
                z17 = true;
            }
            if (z17) {
                x0 x0Var = this.f25045g;
                if (x0Var != null) {
                    return kotlinx.coroutines.l.d(x0Var, null, null, new b(this, z16, runnable, null), 3, null);
                }
                return null;
            }
        }
        synchronized (this.f25047i) {
            this.f25043e.add(runnable);
        }
        return null;
    }
}
