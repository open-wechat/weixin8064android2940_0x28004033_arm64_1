package dh;

import android.os.SystemClock;

/* loaded from: classes11.dex */
public class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f211347a;

    /* renamed from: b, reason: collision with root package name */
    public final long f211348b;

    /* renamed from: c, reason: collision with root package name */
    public final long f211349c;

    public f2(String str) {
        this.f211347a = str;
        this.f211348b = SystemClock.uptimeMillis();
        this.f211349c = System.currentTimeMillis();
    }

    public String toString() {
        return "Stamp{key='" + this.f211347a + "', upTime=" + this.f211348b + ", statMillis=" + this.f211349c + '}';
    }

    public f2(String str, long j16) {
        this.f211347a = str;
        this.f211348b = j16;
        this.f211349c = System.currentTimeMillis();
    }
}
