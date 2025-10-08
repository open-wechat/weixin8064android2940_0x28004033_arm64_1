package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class s implements ServiceConnection {

    /* renamed from: c, reason: collision with root package name */
    public static final ThreadPoolExecutor f202268c = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f202270b = new LinkedBlockingQueue<>(1);

    /* renamed from: a, reason: collision with root package name */
    public boolean f202269a = false;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final IBinder f202271a;

        public a(IBinder iBinder) {
            this.f202271a = iBinder;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                s.this.f202270b.offer(this.f202271a);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            f202268c.execute(new a(iBinder));
        } catch (Throwable unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
