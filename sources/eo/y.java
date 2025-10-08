package eo;

import android.net.LocalServerSocket;
import android.os.Process;

/* loaded from: classes8.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f222353a;

    /* renamed from: b, reason: collision with root package name */
    public volatile int f222354b = 0;

    /* renamed from: c, reason: collision with root package name */
    public LocalServerSocket f222355c = null;

    public y(String str) {
        this.f222353a = str;
    }

    public synchronized void a() {
        if (this.f222355c != null) {
            this.f222354b++;
            return;
        }
        do {
            try {
                this.f222355c = new LocalServerSocket(this.f222353a + Process.myUid());
                this.f222354b = this.f222354b + 1;
                break;
            } catch (Throwable unused) {
                try {
                    Thread.sleep(1L);
                } catch (Throwable unused2) {
                }
            }
        } while (this.f222355c != null);
    }

    public synchronized void b() {
        LocalServerSocket localServerSocket;
        if (this.f222354b == 0) {
            return;
        }
        this.f222354b--;
        if (this.f222354b == 0 && (localServerSocket = this.f222355c) != null) {
            d0.e(localServerSocket);
            this.f222355c = null;
        }
    }

    public synchronized void finalize() {
        LocalServerSocket localServerSocket = this.f222355c;
        if (localServerSocket != null) {
            d0.e(localServerSocket);
            this.f222355c = null;
        }
        super.finalize();
    }
}
