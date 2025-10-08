package qg;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes11.dex */
public final class k implements Runnable, Handler.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final String f336647d;

    /* renamed from: e, reason: collision with root package name */
    public Thread f336648e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f336649f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Queue f336650g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final Handler f336651h = new Handler(Looper.getMainLooper(), this);

    /* renamed from: i, reason: collision with root package name */
    public final long[] f336652i = {0};

    public k(String str) {
        this.f336647d = str;
    }

    public void a(Runnable runnable, String str) {
        synchronized (this.f336650g) {
            if (((LinkedList) this.f336650g).contains(str)) {
                return;
            }
            ((LinkedList) this.f336650g).add(str);
            this.f336649f.put(str, runnable);
            synchronized (this) {
                Thread thread = this.f336648e;
                if (thread == null || !thread.isAlive()) {
                    Thread thread2 = new Thread(this, this.f336647d);
                    this.f336648e = thread2;
                    thread2.start();
                    this.f336651h.removeMessages(1);
                    this.f336651h.sendEmptyMessageDelayed(1, 300000L);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            synchronized (this.f336652i) {
                if (this.f336652i[0] == 0) {
                    return false;
                }
                p pVar = m.f336654h;
                if (pVar != null) {
                    ((com.tencent.mm.plugin.performance.diagnostic.c) pVar).a(o.WarmUpThreadBlocked, new Object[0]);
                }
            }
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f336652i) {
            this.f336652i[0] = System.currentTimeMillis();
        }
        Runnable runnable = null;
        String str = null;
        while (true) {
            if (runnable != null) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    vi.j.c("Matrix.WarmUpDelegate", "Before '%s' task execution..", str);
                    runnable.run();
                    vi.j.c("Matrix.WarmUpDelegate", "After '%s' task execution..", str);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    p pVar = m.f336654h;
                    if (pVar != null) {
                        if ("warm-up".equalsIgnoreCase(str)) {
                            ((com.tencent.mm.plugin.performance.diagnostic.c) pVar).a(o.WarmUpDuration, Long.valueOf(jCurrentTimeMillis2));
                        } else if ("consuming-up".equalsIgnoreCase(str)) {
                            ((com.tencent.mm.plugin.performance.diagnostic.c) pVar).a(o.ConsumeRequestDuration, Long.valueOf(jCurrentTimeMillis2));
                        }
                    }
                } catch (Throwable th6) {
                    synchronized (this.f336652i) {
                        this.f336652i[0] = 0;
                        this.f336651h.removeMessages(1);
                        throw th6;
                    }
                }
            }
            synchronized (this.f336650g) {
                str = (String) ((LinkedList) this.f336650g).poll();
                if (str == null) {
                    synchronized (this.f336652i) {
                        this.f336652i[0] = 0;
                    }
                    this.f336651h.removeMessages(1);
                    return;
                }
                Runnable runnable2 = (Runnable) this.f336649f.remove(str);
                if (runnable2 == null) {
                    synchronized (this.f336652i) {
                        this.f336652i[0] = 0;
                    }
                    this.f336651h.removeMessages(1);
                    return;
                }
                runnable = runnable2;
            }
        }
    }
}
