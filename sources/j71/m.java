package j71;

import java.util.concurrent.FutureTask;

/* loaded from: classes8.dex */
public class m extends FutureTask implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public volatile long f278086d;

    public m(Runnable runnable, Object obj, long j16) {
        super(runnable, obj);
        this.f278086d = 0L;
        this.f278086d = j16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return Long.valueOf(this.f278086d).compareTo(Long.valueOf(((m) obj).f278086d));
    }
}
