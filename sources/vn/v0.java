package vn;

import android.net.LocalServerSocket;
import android.text.TextUtils;

/* loaded from: classes8.dex */
public class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f384930a;

    /* renamed from: b, reason: collision with root package name */
    public volatile LocalServerSocket f384931b = null;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f384932c = 0;

    public v0(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("lockName is null or empty.");
        }
        synchronized (this) {
            this.f384930a = str;
        }
    }

    public synchronized void a() {
        while (!b()) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized boolean b() {
        if (this.f384931b != null) {
            this.f384932c++;
            return true;
        }
        try {
            this.f384931b = new LocalServerSocket(this.f384930a);
            this.f384932c++;
            return true;
        } catch (Throwable unused) {
            this.f384931b = null;
            return false;
        }
    }

    public synchronized void c() {
        if (this.f384932c > 0) {
            this.f384932c--;
        }
        if (this.f384932c == 0 && this.f384931b != null) {
            try {
                this.f384931b.close();
            } catch (Throwable unused) {
            }
            this.f384931b = null;
        }
    }
}
