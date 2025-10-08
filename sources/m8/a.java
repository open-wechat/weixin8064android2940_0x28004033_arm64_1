package m8;

import java.io.EOFException;

/* loaded from: classes15.dex */
public final class a implements g8.e {

    /* renamed from: e, reason: collision with root package name */
    public static final int f303059e = j9.d0.f("ID3");

    /* renamed from: a, reason: collision with root package name */
    public final long f303060a;

    /* renamed from: b, reason: collision with root package name */
    public final b f303061b;

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f303062c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f303063d;

    public a() {
        this(0L);
    }

    @Override // g8.e
    public int a(g8.f fVar, g8.k kVar) throws InterruptedException, EOFException {
        j9.p pVar = this.f303062c;
        int iC = ((g8.b) fVar).c(pVar.f278621a, 0, 2786);
        if (iC == -1) {
            return -1;
        }
        pVar.w(0);
        pVar.v(iC);
        boolean z16 = this.f303063d;
        b bVar = this.f303061b;
        if (!z16) {
            bVar.f303077l = this.f303060a;
            this.f303063d = true;
        }
        bVar.a(pVar);
        return 0;
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.f303061b.e(gVar, new g0(0, 1));
        gVar.i();
        gVar.n(new g8.l(-9223372036854775807L));
    }

    @Override // g8.e
    public boolean e(g8.f fVar) throws InterruptedException, EOFException {
        int iA;
        j9.p pVar = new j9.p(10);
        int i16 = 0;
        while (true) {
            ((g8.b) fVar).b(pVar.f278621a, 0, 10, false);
            pVar.w(0);
            if (pVar.o() != f303059e) {
                break;
            }
            pVar.x(3);
            int iL = pVar.l();
            i16 += iL + 10;
            ((g8.b) fVar).a(iL, false);
        }
        g8.b bVar = (g8.b) fVar;
        bVar.f236655e = 0;
        bVar.a(i16, false);
        int i17 = 0;
        int i18 = i16;
        while (true) {
            bVar.b(pVar.f278621a, 0, 5, false);
            pVar.w(0);
            if (pVar.r() != 2935) {
                bVar.f236655e = 0;
                i18++;
                if (i18 - i16 >= 8192) {
                    return false;
                }
                bVar.a(i18, false);
                i17 = 0;
            } else {
                i17++;
                if (i17 >= 4) {
                    return true;
                }
                byte[] bArr = pVar.f278621a;
                if (bArr.length < 5) {
                    iA = -1;
                } else {
                    byte b16 = bArr[4];
                    iA = d8.a.a((b16 & 192) >> 6, b16 & 63);
                }
                if (iA == -1) {
                    return false;
                }
                bVar.a(iA - 5, false);
            }
        }
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        this.f303063d = false;
        this.f303061b.b();
    }

    public a(long j16) {
        this.f303060a = j16;
        this.f303061b = new b(null);
        this.f303062c = new j9.p(2786);
    }
}
