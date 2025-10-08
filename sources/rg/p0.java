package rg;

import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f345365d;

    public p0(u0 u0Var) {
        this.f345365d = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper looper;
        HandlerThread handlerThread;
        Looper looper2;
        Looper looper3;
        HandlerThread handlerThread2;
        Looper looper4;
        u0 u0Var = this.f345365d;
        List list = u0Var.f345405a;
        k1 k1Var = u0Var.f345408d;
        synchronized (list) {
            vi.j.c("Matrix.battery.LooperTaskMonitorFeatureKt", "#startWatching", new Object[0]);
            if (k1Var.A()) {
                for (Thread thread : Thread.getAllStackTraces().keySet()) {
                    if (Looper.getMainLooper().getThread() == thread) {
                        if (!((HashMap) u0Var.f345406b).containsKey(Looper.getMainLooper())) {
                            u0Var.a(FlattProperty.PROC_MM, Looper.getMainLooper());
                        }
                    } else if ((thread instanceof HandlerThread) && (looper3 = ((HandlerThread) thread).getLooper()) != null && !((HashMap) u0Var.f345406b).containsKey(looper3) && (looper4 = (handlerThread2 = (HandlerThread) thread).getLooper()) != null) {
                        String name = handlerThread2.getName();
                        kotlin.jvm.internal.o.f(name, "getName(...)");
                        u0Var.a(name, looper4);
                    }
                }
            } else {
                if (k1Var.B()) {
                    if (!((HashMap) u0Var.f345406b).containsKey(Looper.getMainLooper())) {
                        u0Var.a(FlattProperty.PROC_MM, Looper.getMainLooper());
                    }
                }
                Collection<Thread> collectionKeySet = ph5.p0.f327427d;
                Collection<String> collection = k1Var.f436284a.f423264d.f423233w;
                if (collection == null) {
                    collection = collectionKeySet;
                }
                for (String str : collection) {
                    if (!TextUtils.isEmpty(str) && !wk5.i0.n(FlattProperty.PROC_MM, str, true) && !((ArrayList) u0Var.f345405a).contains(str)) {
                        if (collectionKeySet.isEmpty()) {
                            collectionKeySet = Thread.getAllStackTraces().keySet();
                        }
                        for (Thread thread2 : collectionKeySet) {
                            if (Looper.getMainLooper().getThread() != thread2) {
                                String name2 = thread2.getName();
                                kotlin.jvm.internal.o.f(name2, "getName(...)");
                                if (wk5.n0.y(name2, str, false) && (thread2 instanceof HandlerThread) && (looper = ((HandlerThread) thread2).getLooper()) != null && !((HashMap) u0Var.f345406b).containsKey(looper) && (looper2 = (handlerThread = (HandlerThread) thread2).getLooper()) != null) {
                                    String name3 = handlerThread.getName();
                                    kotlin.jvm.internal.o.f(name3, "getName(...)");
                                    u0Var.a(name3, looper2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
