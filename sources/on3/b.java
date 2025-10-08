package on3;

/* loaded from: classes10.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f321113d;

    public b(long j16) {
        this.f321113d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.f321122b.remove(Long.valueOf(this.f321113d));
    }
}
