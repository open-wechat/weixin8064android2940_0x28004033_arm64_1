package n8;

import c8.x;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import g8.e;
import g8.f;
import g8.g;
import g8.k;
import g8.m;
import g8.o;
import j9.d0;
import j9.p;
import java.io.EOFException;

/* loaded from: classes15.dex */
public final class a implements e, m {

    /* renamed from: a, reason: collision with root package name */
    public g f309359a;

    /* renamed from: b, reason: collision with root package name */
    public o f309360b;

    /* renamed from: c, reason: collision with root package name */
    public b f309361c;

    /* renamed from: d, reason: collision with root package name */
    public int f309362d;

    /* renamed from: e, reason: collision with root package name */
    public int f309363e;

    @Override // g8.e
    public int a(f fVar, k kVar) throws x, InterruptedException, EOFException {
        if (this.f309361c == null) {
            b bVarA = d.a(fVar);
            this.f309361c = bVarA;
            if (bVarA == null) {
                throw new x("Unsupported or unrecognized wav header.");
            }
            int i16 = bVarA.f309365b;
            int i17 = bVarA.f309368e * i16;
            int i18 = bVarA.f309364a;
            this.f309360b.a(Format.b(null, MimeTypes.AUDIO_RAW, null, i17 * i18, 32768, i18, i16, bVarA.f309369f, null, null, 0, null));
            this.f309362d = this.f309361c.f309367d;
        }
        b bVar = this.f309361c;
        if (!((bVar.f309370g == 0 || bVar.f309371h == 0) ? false : true)) {
            fVar.getClass();
            bVar.getClass();
            g8.b bVar2 = (g8.b) fVar;
            bVar2.f236655e = 0;
            p pVar = new p(8);
            c cVarA = c.a(fVar, pVar);
            while (true) {
                int iF = d0.f("data");
                int i19 = cVarA.f309372a;
                long j16 = cVarA.f309373b;
                if (i19 == iF) {
                    bVar2.f(8);
                    bVar.f309370g = bVar2.f236653c;
                    bVar.f309371h = j16;
                    this.f309359a.n(this);
                    break;
                }
                long j17 = j16 + 8;
                int iF2 = d0.f("RIFF");
                int i26 = cVarA.f309372a;
                if (i26 == iF2) {
                    j17 = 12;
                }
                if (j17 > 2147483647L) {
                    throw new x("Chunk is too large (~2GB+) to skip; id: " + i26);
                }
                bVar2.f((int) j17);
                cVarA = c.a(fVar, pVar);
            }
        }
        int iB = this.f309360b.b(fVar, 32768 - this.f309363e, true);
        if (iB != -1) {
            this.f309363e += iB;
        }
        int i27 = this.f309363e;
        int i28 = this.f309362d;
        int i29 = i27 / i28;
        if (i29 > 0) {
            long j18 = ((((g8.b) fVar).f236653c - i27) * 1000000) / this.f309361c.f309366c;
            int i36 = i29 * i28;
            int i37 = i27 - i36;
            this.f309363e = i37;
            this.f309360b.c(j18, 1, i36, i37, null);
        }
        return iB == -1 ? -1 : 0;
    }

    @Override // g8.m
    public boolean b() {
        return true;
    }

    @Override // g8.m
    public long c(long j16) {
        b bVar = this.f309361c;
        long j17 = (j16 * bVar.f309366c) / 1000000;
        long j18 = bVar.f309367d;
        return Math.min((j17 / j18) * j18, bVar.f309371h - j18) + bVar.f309370g;
    }

    @Override // g8.e
    public void d(g gVar) {
        this.f309359a = gVar;
        this.f309360b = gVar.k(0, 1);
        this.f309361c = null;
        gVar.i();
    }

    @Override // g8.e
    public boolean e(f fVar) {
        return d.a(fVar) != null;
    }

    @Override // g8.m
    public long g() {
        return ((this.f309361c.f309371h / r0.f309367d) * 1000000) / r0.f309365b;
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        this.f309363e = 0;
    }
}
