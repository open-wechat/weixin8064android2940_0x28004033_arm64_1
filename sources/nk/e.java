package nk;

/* loaded from: classes11.dex */
public abstract class e implements k {

    /* renamed from: o, reason: collision with root package name */
    public static final Object f312423o = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final int f312424a;

    /* renamed from: b, reason: collision with root package name */
    public l f312425b;

    /* renamed from: l, reason: collision with root package name */
    public String f312435l;

    /* renamed from: n, reason: collision with root package name */
    public l f312437n;

    /* renamed from: c, reason: collision with root package name */
    public int f312426c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f312427d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f312428e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f312429f = 44100;

    /* renamed from: g, reason: collision with root package name */
    public int f312430g = 2;

    /* renamed from: h, reason: collision with root package name */
    public int f312431h = 2;

    /* renamed from: i, reason: collision with root package name */
    public boolean f312432i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f312433j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f312434k = false;

    /* renamed from: m, reason: collision with root package name */
    public byte[][] f312436m = new byte[2][];

    public e(int i16) {
        this.f312424a = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    @Override // nk.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] a(byte[] r11) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nk.e.a(byte[]):byte[]");
    }

    @Override // nk.k
    public void b() {
    }

    @Override // nk.k
    public kk.e c(int i16) {
        return null;
    }

    @Override // nk.k
    public void d() {
    }

    public l e() {
        return c.a(this.f312424a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] f(byte[] r13) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nk.e.f(byte[]):byte[]");
    }

    public void g(int i16, int i17, int i18) {
        synchronized (this) {
            int i19 = this.f312426c;
            this.f312426c = i16;
            this.f312427d = i17;
            this.f312428e = i18;
            if (this.f312429f != i16) {
                l lVar = this.f312425b;
                if (lVar == null) {
                    l lVarE = e();
                    this.f312425b = lVarE;
                    lVarE.b(this.f312435l, this.f312426c, this.f312428e, this.f312429f, this.f312431h);
                } else if (lVar != null && i19 != i16) {
                    lVar.release();
                    l lVarE2 = e();
                    this.f312425b = lVarE2;
                    lVarE2.b(this.f312435l, this.f312426c, this.f312428e, this.f312429f, this.f312431h);
                }
                if (this.f312427d == 2 && this.f312430g == 2) {
                    l lVar2 = this.f312437n;
                    if (lVar2 == null) {
                        l lVarE3 = e();
                        this.f312437n = lVarE3;
                        lVarE3.b(this.f312435l + "RResample", this.f312426c, this.f312428e, this.f312429f, this.f312431h);
                    } else if (lVar2 != null && i19 != this.f312426c) {
                        lVar2.release();
                        l lVarE4 = e();
                        this.f312437n = lVarE4;
                        lVarE4.b(this.f312435l + "RResample", this.f312426c, this.f312428e, this.f312429f, this.f312431h);
                    }
                }
                this.f312434k = true;
            } else {
                this.f312434k = false;
                l lVar3 = this.f312425b;
                if (lVar3 != null) {
                    lVar3.release();
                    this.f312425b = null;
                }
            }
            if (this.f312431h != this.f312428e) {
                this.f312433j = true;
            }
            if (this.f312430g != this.f312427d) {
                this.f312432i = true;
            }
        }
    }

    @Override // nk.k
    public void release() {
        synchronized (this) {
            l lVar = this.f312425b;
            if (lVar != null) {
                lVar.release();
                this.f312425b = null;
            }
            l lVar2 = this.f312437n;
            if (lVar2 != null) {
                lVar2.release();
                this.f312437n = null;
            }
        }
    }
}
