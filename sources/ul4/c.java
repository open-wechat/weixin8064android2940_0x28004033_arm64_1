package ul4;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f374064a = 0;

    /* renamed from: b, reason: collision with root package name */
    public float f374065b = -1.0f;

    /* renamed from: c, reason: collision with root package name */
    public float f374066c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f374067d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f374068e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int f374069f = -1;

    /* renamed from: g, reason: collision with root package name */
    public float f374070g = -1.0f;

    /* renamed from: h, reason: collision with root package name */
    public float f374071h = -1.0f;

    /* renamed from: i, reason: collision with root package name */
    public float f374072i = -1.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f374073j = -1.0f;

    /* renamed from: k, reason: collision with root package name */
    public int f374074k = -1;

    public int a() {
        boolean z16 = false;
        if (!(this.f374065b >= 0.0f && this.f374066c >= 0.0f && this.f374067d >= 0.0f && this.f374068e >= 0.0f && this.f374069f >= 0)) {
            return 0;
        }
        if (this.f374070g >= 0.0f && this.f374071h >= 0.0f && this.f374072i >= 0.0f && this.f374073j >= 0.0f && this.f374074k >= 0) {
            z16 = true;
        }
        if (z16) {
            return (Math.abs((int) (this.f374067d - this.f374072i)) > 30 || Math.abs((int) (this.f374068e - this.f374073j)) > 30 || this.f374069f != this.f374074k) ? 3 : 2;
        }
        return 1;
    }
}
