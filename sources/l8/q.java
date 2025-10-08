package l8;

/* loaded from: classes15.dex */
public final class q extends n {

    /* renamed from: n, reason: collision with root package name */
    public p f296539n;

    /* renamed from: o, reason: collision with root package name */
    public int f296540o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f296541p;

    /* renamed from: q, reason: collision with root package name */
    public t f296542q;

    /* renamed from: r, reason: collision with root package name */
    public r f296543r;

    @Override // l8.n
    public void a(long j16) {
        this.f296524g = j16;
        this.f296541p = j16 != 0;
        t tVar = this.f296542q;
        this.f296540o = tVar != null ? tVar.f296548d : 0;
    }

    @Override // l8.n
    public long b(j9.p pVar) {
        byte b16 = pVar.f278621a[0];
        if ((b16 & 1) == 1) {
            return -1L;
        }
        p pVar2 = this.f296539n;
        boolean z16 = pVar2.f296537c[(b16 >> 1) & (255 >>> (8 - pVar2.f296538d))].f296544a;
        t tVar = pVar2.f296535a;
        int i16 = !z16 ? tVar.f296548d : tVar.f296549e;
        long j16 = this.f296541p ? (this.f296540o + i16) / 4 : 0;
        pVar.v(pVar.f278623c + 4);
        byte[] bArr = pVar.f278621a;
        int i17 = pVar.f278623c;
        bArr[i17 - 4] = (byte) (j16 & 255);
        bArr[i17 - 3] = (byte) ((j16 >>> 8) & 255);
        bArr[i17 - 2] = (byte) ((j16 >>> 16) & 255);
        bArr[i17 - 1] = (byte) ((j16 >>> 24) & 255);
        this.f296541p = true;
        this.f296540o = i16;
        return j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x03e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03e3  */
    @Override // l8.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(j9.p r21, long r22, l8.l r24) throws c8.x {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l8.q.c(j9.p, long, l8.l):boolean");
    }

    @Override // l8.n
    public void d(boolean z16) {
        super.d(z16);
        if (z16) {
            this.f296539n = null;
            this.f296542q = null;
            this.f296543r = null;
        }
        this.f296540o = 0;
        this.f296541p = false;
    }
}
