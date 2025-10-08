package eo;

import android.os.SystemClock;

/* loaded from: classes4.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public long f222314a;

    public j() {
        b();
    }

    public long a() {
        return SystemClock.elapsedRealtime() - this.f222314a;
    }

    public void b() {
        this.f222314a = SystemClock.elapsedRealtime();
    }
}
