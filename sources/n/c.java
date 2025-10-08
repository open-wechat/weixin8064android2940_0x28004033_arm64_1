package n;

import ho1.k0;
import ho1.l0;
import ho1.v;
import io1.w;
import java.security.NoSuchAlgorithmException;
import java.util.Set;
import jo1.f;

/* loaded from: classes15.dex */
public final class c implements w {

    /* renamed from: a */
    public long f307874a;

    /* renamed from: b */
    public final long[] f307875b = new long[21];

    /* renamed from: c */
    public final /* synthetic */ long f307876c;

    /* renamed from: d */
    public final /* synthetic */ v f307877d;

    /* renamed from: e */
    public final /* synthetic */ long[] f307878e;

    /* renamed from: f */
    public final /* synthetic */ f f307879f;

    /* renamed from: g */
    public final /* synthetic */ int f307880g;

    /* renamed from: h */
    public final /* synthetic */ Set f307881h;

    /* renamed from: i */
    public final /* synthetic */ byte[] f307882i;

    public c(long j16, v vVar, long[] jArr, f fVar, int i16, Set set, byte[] bArr) {
        this.f307876c = j16;
        this.f307877d = vVar;
        this.f307878e = jArr;
        this.f307879f = fVar;
        this.f307880g = i16;
        this.f307881h = set;
        this.f307882i = bArr;
    }

    @Override // io1.w
    public void a(int i16, long j16) throws InterruptedException, NoSuchAlgorithmException {
        l0.g(2, null, 2, null);
        long j17 = j16 - this.f307874a;
        v vVar = this.f307877d;
        synchronized (vVar) {
            vVar.f263739f += j17;
        }
        k0 k0Var = this.f307877d.f263734a;
        if (k0Var != null) {
            long[] jArr = this.f307878e;
            synchronized (k0Var) {
                k0Var.f263676c -= j17;
                k0Var.f263677d -= j17;
                for (int i17 = 0; i17 < 21; i17++) {
                    long[] jArr2 = k0Var.f263685l;
                    jArr2[i17] = jArr2[i17] - (jArr[i17] - this.f307875b[i17]);
                }
            }
        }
        v.d(this.f307877d, false, false, 2, null);
        this.f307874a = j16;
        ph5.v.n(this.f307878e, this.f307875b, 0, 0, 0, 14, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0087 A[Catch: all -> 0x0098, TryCatch #0 {, blocks: (B:65:0x0057, B:68:0x0066, B:73:0x0080, B:75:0x0087, B:77:0x008d), top: B:93:0x0057 }] */
    @Override // io1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(boolean r19, long r20, int r22) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.c.b(boolean, long, int):void");
    }
}
