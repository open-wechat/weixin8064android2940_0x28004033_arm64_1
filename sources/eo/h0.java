package eo;

import android.net.LocalServerSocket;
import android.os.Process;
import android.text.TextUtils;

/* loaded from: classes8.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f222311a;

    /* renamed from: b, reason: collision with root package name */
    public volatile LocalServerSocket f222312b = null;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f222313c = 0;

    public h0(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("lockName is null or empty.");
        }
        synchronized (this) {
            this.f222311a = str + "-" + Process.myUid();
        }
    }

    public synchronized boolean a() {
        if (this.f222312b != null) {
            this.f222313c++;
            return true;
        }
        try {
            this.f222312b = new LocalServerSocket(this.f222311a);
            this.f222313c++;
            return true;
        } catch (Throwable unused) {
            this.f222312b = null;
            return false;
        }
    }

    public synchronized void b() {
        if (this.f222313c > 0) {
            this.f222313c--;
        }
        if (this.f222313c == 0 && this.f222312b != null) {
            try {
                this.f222312b.close();
            } catch (Throwable unused) {
            }
            this.f222312b = null;
        }
    }
}
