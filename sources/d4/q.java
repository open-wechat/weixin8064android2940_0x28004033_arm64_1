package d4;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public class q implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final String f208055d;

    /* renamed from: e, reason: collision with root package name */
    public final int f208056e;

    public q(String str, int i16) {
        this.f208055d = str;
        this.f208056e = i16;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new p(runnable, this.f208055d, this.f208056e);
    }
}
