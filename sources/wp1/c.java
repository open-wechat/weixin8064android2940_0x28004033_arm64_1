package wp1;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f394164a = 0;

    /* renamed from: b, reason: collision with root package name */
    public float f394165b = -1.0f;

    /* renamed from: c, reason: collision with root package name */
    public float f394166c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f394167d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f394168e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int f394169f = -1;

    /* renamed from: g, reason: collision with root package name */
    public float f394170g = -1.0f;

    /* renamed from: h, reason: collision with root package name */
    public float f394171h = -1.0f;

    /* renamed from: i, reason: collision with root package name */
    public float f394172i = -1.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f394173j = -1.0f;

    /* renamed from: k, reason: collision with root package name */
    public int f394174k = -1;

    public int a() {
        boolean z16 = false;
        if (!(this.f394165b >= 0.0f && this.f394166c >= 0.0f && this.f394167d >= 0.0f && this.f394168e >= 0.0f && this.f394169f >= 0)) {
            return 0;
        }
        if (this.f394170g >= 0.0f && this.f394171h >= 0.0f && this.f394172i >= 0.0f && this.f394173j >= 0.0f && this.f394174k >= 0) {
            z16 = true;
        }
        if (z16) {
            return (Math.abs((int) (this.f394167d - this.f394172i)) > 30 || Math.abs((int) (this.f394168e - this.f394173j)) > 30 || this.f394169f != this.f394174k) ? 3 : 2;
        }
        return 1;
    }
}
