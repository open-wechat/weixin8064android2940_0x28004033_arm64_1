package m8;

import java.io.EOFException;

/* loaded from: classes15.dex */
public final class c implements g8.e {

    /* renamed from: e, reason: collision with root package name */
    public static final int f303083e = j9.d0.f("ID3");

    /* renamed from: a, reason: collision with root package name */
    public final long f303084a;

    /* renamed from: b, reason: collision with root package name */
    public final d f303085b;

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f303086c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f303087d;

    public c() {
        this(0L);
    }

    @Override // g8.e
    public int a(g8.f fVar, g8.k kVar) throws InterruptedException, EOFException {
        j9.p pVar = this.f303086c;
        int iC = ((g8.b) fVar).c(pVar.f278621a, 0, 200);
        if (iC == -1) {
            return -1;
        }
        pVar.w(0);
        pVar.v(iC);
        boolean z16 = this.f303087d;
        d dVar = this.f303085b;
        if (!z16) {
            dVar.f303117o = this.f303084a;
            this.f303087d = true;
        }
        dVar.a(pVar);
        return 0;
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.f303085b.e(gVar, new g0(0, 1));
        gVar.i();
        gVar.n(new g8.l(-9223372036854775807L));
    }

    @Override // g8.e
    public boolean e(g8.f fVar) throws InterruptedException, EOFException {
        j9.p pVar = new j9.p(10);
        byte[] bArr = pVar.f278621a;
        j9.o oVar = new j9.o(bArr, bArr.length);
        int i16 = 0;
        while (true) {
            ((g8.b) fVar).b(pVar.f278621a, 0, 10, false);
            pVar.w(0);
            if (pVar.o() != f303083e) {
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
        int i18 = 0;
        int i19 = i16;
        while (true) {
            bVar.b(pVar.f278621a, 0, 2, false);
            pVar.w(0);
            if ((pVar.r() & 65526) != 65520) {
                bVar.f236655e = 0;
                i19++;
                if (i19 - i16 >= 8192) {
                    return false;
                }
                bVar.a(i19, false);
                i17 = 0;
                i18 = 0;
            } else {
                i17++;
                if (i17 >= 4 && i18 > 188) {
                    return true;
                }
                bVar.b(pVar.f278621a, 0, 4, false);
                oVar.e(14);
                int iD = oVar.d(13);
                if (iD <= 6) {
                    return false;
                }
                bVar.a(iD - 6, false);
                i18 += iD;
            }
        }
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        this.f303087d = false;
        d dVar = this.f303085b;
        dVar.f303110h = 0;
        dVar.f303111i = 0;
        dVar.f303112j = 256;
    }

    public c(long j16) {
        this.f303084a = j16;
        this.f303085b = new d(true, null);
        this.f303086c = new j9.p(200);
    }
}
