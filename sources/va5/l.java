package va5;

/* loaded from: classes14.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public long f380713a;

    /* renamed from: b, reason: collision with root package name */
    public float f380714b;

    /* renamed from: c, reason: collision with root package name */
    public int f380715c;

    public l() {
        int i16 = xk5.f.f424581b;
        this.f380713a = System.nanoTime() - xk5.f.f424580a;
        this.f380714b = 1.0f;
        this.f380715c = 255;
    }

    public final void a(float f16) {
        if (f16 == this.f380714b) {
            return;
        }
        this.f380714b = f16;
        this.f380715c = (int) (f16 * 255);
    }
}
