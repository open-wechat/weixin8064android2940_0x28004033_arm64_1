package ho1;

import com.tencent.mm.vfs.w6;
import nt0.o7;
import nt0.p9;

/* loaded from: classes7.dex */
public final class x implements jo1.k, p9 {

    /* renamed from: d, reason: collision with root package name */
    public final o7 f263754d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f263755e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer[] f263756f;

    /* renamed from: g, reason: collision with root package name */
    public final int f263757g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f263758h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f263759i;

    /* renamed from: m, reason: collision with root package name */
    public volatile int f263760m;

    public x(int i16, o7 o7Var, boolean z16) {
        this.f263754d = o7Var;
        this.f263755e = z16;
        Integer[] numArr = {3, 5, 1, 1};
        this.f263756f = numArr;
        int iIntValue = 0;
        for (Integer num : numArr) {
            iIntValue += num.intValue();
        }
        this.f263757g = i16 * iIntValue;
        this.f263758h = new int[this.f263756f.length];
    }

    @Override // jo1.k
    public void D2(int i16, int i17) {
        this.f263758h[0] = i16;
        a();
    }

    @Override // jo1.k
    public void W4() {
    }

    public final oh5.f0 a() {
        o7 o7Var = this.f263754d;
        if (o7Var == null) {
            return null;
        }
        int[] iArr = this.f263758h;
        int length = iArr.length;
        int i16 = 0;
        int iIntValue = 0;
        int i17 = 0;
        while (i16 < length) {
            iIntValue += iArr[i16] * this.f263756f[i17].intValue();
            i16++;
            i17++;
        }
        o7Var.b(iIntValue, this.f263757g);
        return oh5.f0.f319900a;
    }

    @Override // nt0.p9
    public void b(int i16, int i17) {
        this.f263758h[1] = i16;
        a();
    }

    @Override // nt0.p9
    public void d(boolean z16, int i16) {
        this.f263760m = i16;
        if (z16 || !this.f263755e) {
            return;
        }
        io1.l1.f271585d.a();
    }

    @Override // jo1.k
    public void e6(boolean z16, long j16) {
        this.f263759i = j16;
        if (!z16 && this.f263755e) {
            w6.f("wcf://image2/");
            w6.f("wcf://video/");
            w6.f("wcf://voice2/");
            w6.f("wcf://attachment/");
            w6.f("wcf://record/");
            w6.f("wcf://c2c/");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Done delete files", null);
    }
}
