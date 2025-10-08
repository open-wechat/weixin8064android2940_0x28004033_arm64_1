package ll0;

import de5.j;

/* loaded from: classes6.dex */
public final class e implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f298675d;

    public e(Runnable runnable) {
        this.f298675d = runnable;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f298675d.getClass().getName();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f298675d.run();
    }
}
