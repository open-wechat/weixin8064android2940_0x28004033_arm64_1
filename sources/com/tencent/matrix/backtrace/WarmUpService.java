package com.tencent.matrix.backtrace;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Messenger;
import com.tencent.matrix.xlog.XLogNative;
import java.util.concurrent.atomic.AtomicInteger;
import qg.g0;
import qg.m;
import qg.u;
import qg.v;
import vi.g;
import vi.j;

/* loaded from: classes11.dex */
public class WarmUpService extends Service {

    /* renamed from: f */
    public static volatile boolean f33953f;

    /* renamed from: g */
    public static volatile boolean f33954g;

    /* renamed from: h */
    public static HandlerThread f33955h;

    /* renamed from: i */
    public static Handler f33956i;

    /* renamed from: m */
    public static final AtomicInteger f33957m = new AtomicInteger(0);

    /* renamed from: n */
    public static final byte[] f33958n = new byte[0];

    /* renamed from: d */
    public final Messenger f33959d = new Messenger(new u(this, g.b().getLooper()));

    /* renamed from: e */
    public final m f33960e = new m();

    public static void a(boolean z16) {
        j.c("Matrix.WarmUpService", "Schedule suicide", new Object[0]);
        synchronized (f33958n) {
            if (z16 || f33957m.decrementAndGet() == 0) {
                f33956i.sendEmptyMessageDelayed(1, 60000L);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (!f33954g) {
            synchronized (WarmUpService.class) {
                if (!f33954g) {
                    j.c("Matrix.WarmUpService", "Init called.", new Object[0]);
                    g0.d();
                    boolean booleanExtra = intent.getBooleanExtra("enable-logger", false);
                    String stringExtra = intent.getStringExtra("path-of-xlog-so");
                    j.c("Matrix.WarmUpService", "Enable logger: %s", Boolean.valueOf(booleanExtra));
                    j.c("Matrix.WarmUpService", "Path of XLog: %s", stringExtra);
                    XLogNative.a(stringExtra);
                    WeChatBacktraceNative.enableLogger(booleanExtra);
                    f33954g = true;
                }
            }
        }
        return this.f33959d.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (f33953f) {
            return;
        }
        synchronized (WarmUpService.class) {
            if (f33953f) {
                return;
            }
            synchronized (f33958n) {
                if (f33955h == null) {
                    HandlerThread handlerThread = new HandlerThread("backtrace-recycler");
                    f33955h = handlerThread;
                    handlerThread.start();
                    f33956i = new Handler(f33955h.getLooper(), new v(null));
                }
            }
            a(true);
            f33953f = true;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        return 2;
    }
}
