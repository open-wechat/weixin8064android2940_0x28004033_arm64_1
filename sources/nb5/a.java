package nb5;

import android.os.SystemClock;
import l.o;

/* loaded from: classes11.dex */
public abstract class a implements o {

    /* renamed from: d, reason: collision with root package name */
    public String[] f309752d = l.a.f294774a;

    /* renamed from: e, reason: collision with root package name */
    public boolean f309753e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f309754f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f309755g = 0;

    @Override // l.o
    public boolean c() {
        return this.f309753e;
    }

    @Override // l.o
    public boolean d() {
        return l.a.f294774a != this.f309752d;
    }

    public void h() {
        this.f309754f = (int) (SystemClock.elapsedRealtime() - this.f309755g);
    }
}
