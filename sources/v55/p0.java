package v55;

/* loaded from: classes8.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f378958a = {-1};

    /* renamed from: b, reason: collision with root package name */
    public final o0 f378959b;

    public p0(o0 o0Var) {
        this.f378959b = o0Var;
    }

    public boolean a() {
        int[] iArr = this.f378958a;
        if (-1 == iArr[0]) {
            synchronized (iArr) {
                int[] iArr2 = this.f378958a;
                if (-1 == iArr2[0]) {
                    iArr2[0] = this.f378959b.a() ? 1 : 0;
                    return 1 == this.f378958a[0];
                }
            }
        }
        return 1 == this.f378958a[0];
    }

    public void b() {
        int[] iArr = this.f378958a;
        if (-1 != iArr[0]) {
            synchronized (iArr) {
                this.f378958a[0] = -1;
            }
        }
    }
}
