package h9;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class o implements b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f259997a;

    /* renamed from: b, reason: collision with root package name */
    public final int f259998b;

    /* renamed from: c, reason: collision with root package name */
    public final a[] f259999c;

    /* renamed from: d, reason: collision with root package name */
    public int f260000d;

    /* renamed from: e, reason: collision with root package name */
    public int f260001e;

    /* renamed from: f, reason: collision with root package name */
    public int f260002f;

    /* renamed from: g, reason: collision with root package name */
    public a[] f260003g;

    public o(boolean z16, int i16) {
        j9.a.a(i16 > 0);
        this.f259997a = z16;
        this.f259998b = i16;
        this.f260002f = 0;
        this.f260003g = new a[100];
        this.f259999c = new a[1];
    }

    public synchronized void a(a[] aVarArr) {
        int i16 = this.f260002f;
        int length = aVarArr.length + i16;
        a[] aVarArr2 = this.f260003g;
        if (length >= aVarArr2.length) {
            this.f260003g = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i16 + aVarArr.length));
        }
        for (a aVar : aVarArr) {
            byte[] bArr = aVar.f259945a;
            j9.a.a(bArr == null || bArr.length == this.f259998b);
            a[] aVarArr3 = this.f260003g;
            int i17 = this.f260002f;
            this.f260002f = i17 + 1;
            aVarArr3[i17] = aVar;
        }
        this.f260001e -= aVarArr.length;
        notifyAll();
    }

    public synchronized void b() {
        int i16 = this.f260000d;
        int i17 = this.f259998b;
        int i18 = j9.d0.f278579a;
        int iMax = Math.max(0, (((i16 + i17) - 1) / i17) - this.f260001e);
        int i19 = this.f260002f;
        if (iMax >= i19) {
            return;
        }
        Arrays.fill(this.f260003g, iMax, i19, (Object) null);
        this.f260002f = iMax;
    }
}
