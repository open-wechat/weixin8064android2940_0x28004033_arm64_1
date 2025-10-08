package cc4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public int f22827a;

    /* renamed from: b, reason: collision with root package name */
    public int f22828b;

    /* renamed from: c, reason: collision with root package name */
    public int f22829c;

    /* renamed from: d, reason: collision with root package name */
    public long f22830d;

    /* renamed from: e, reason: collision with root package name */
    public long f22831e;

    /* renamed from: h, reason: collision with root package name */
    public boolean f22834h;

    /* renamed from: j, reason: collision with root package name */
    public long f22836j;

    /* renamed from: l, reason: collision with root package name */
    public boolean f22838l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f22839m;

    /* renamed from: f, reason: collision with root package name */
    public float f22832f = 1.0f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f22833g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f22835i = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f22837k = 1;

    public abstract long a();

    public abstract float b();

    public abstract long c();

    public abstract long d();

    public abstract boolean e();

    public final void f() {
        float f16 = this.f22831e - this.f22830d;
        float f17 = this.f22832f;
        long j16 = (long) (f16 / f17);
        int iCeil = (int) Math.ceil(f17);
        LinkedList linkedList = this.f22833g;
        linkedList.clear();
        int i16 = j16 >= 1000 ? 500 : 200;
        for (int i17 = 0; i17 < iCeil; i17++) {
            m mVar = new m();
            long j17 = i16;
            long jC = fi5.d.c(((((i17 * j16) + this.f22830d) + (j16 / 2)) * 1.0f) / i16) * j17;
            mVar.f22880a = jC;
            long j18 = this.f22831e;
            if (jC >= j18) {
                mVar.f22880a = ((j18 - 1) / j17) * j17;
            }
            linkedList.add(mVar);
        }
    }

    public final void g() {
        float fD = d();
        float f16 = this.f22832f;
        long j16 = (long) (fD / f16);
        int iCeil = (int) Math.ceil(f16);
        LinkedList linkedList = this.f22833g;
        linkedList.clear();
        for (int i16 = 0; i16 < iCeil; i16++) {
            m mVar = new m();
            long j17 = 500;
            long jC = fi5.d.c((((i16 * j16) + (j16 / 2)) * 1.0f) / 500) * j17;
            mVar.f22880a = jC;
            if (jC >= d()) {
                mVar.f22880a = ((d() - 1) / j17) * j17;
            }
            linkedList.add(mVar);
        }
    }
}
