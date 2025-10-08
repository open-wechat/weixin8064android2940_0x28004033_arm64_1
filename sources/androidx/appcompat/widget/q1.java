package androidx.appcompat.widget;

/* loaded from: classes6.dex */
public class q1 {

    /* renamed from: a, reason: collision with root package name */
    public int f5543a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f5544b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f5545c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f5546d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f5547e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f5548f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5549g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5550h = false;

    public void a(int i16, int i17) {
        this.f5545c = i16;
        this.f5546d = i17;
        this.f5550h = true;
        if (this.f5549g) {
            if (i17 != Integer.MIN_VALUE) {
                this.f5543a = i17;
            }
            if (i16 != Integer.MIN_VALUE) {
                this.f5544b = i16;
                return;
            }
            return;
        }
        if (i16 != Integer.MIN_VALUE) {
            this.f5543a = i16;
        }
        if (i17 != Integer.MIN_VALUE) {
            this.f5544b = i17;
        }
    }
}
