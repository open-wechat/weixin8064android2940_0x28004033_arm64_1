package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class x1 extends y1 {

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f293346f;

    public x1(long j16, Runnable runnable) {
        super(j16);
        this.f293346f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f293346f.run();
    }

    @Override // kotlinx.coroutines.y1
    public String toString() {
        return super.toString() + this.f293346f;
    }
}
