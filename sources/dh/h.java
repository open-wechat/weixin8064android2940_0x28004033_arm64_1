package dh;

import android.os.SystemClock;

/* loaded from: classes11.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f211365a = SystemClock.uptimeMillis();

    /* renamed from: b, reason: collision with root package name */
    public final Object f211366b;

    /* renamed from: c, reason: collision with root package name */
    public final long f211367c;

    public h(Object obj, long j16) {
        this.f211366b = obj;
        this.f211367c = j16;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.f211365a >= this.f211367c;
    }
}
