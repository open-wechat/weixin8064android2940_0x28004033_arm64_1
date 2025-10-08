package g8;

import com.google.android.exoplayer2.Format;
import j9.p;
import java.io.EOFException;

/* loaded from: classes15.dex */
public final class d implements o {
    @Override // g8.o
    public void a(Format format) {
    }

    @Override // g8.o
    public int b(f fVar, int i16, boolean z16) throws InterruptedException, EOFException {
        b bVar = (b) fVar;
        int iMin = Math.min(bVar.f236656f, i16);
        bVar.g(iMin);
        if (iMin == 0) {
            iMin = bVar.d(b.f236650g, 0, Math.min(i16, 4096), 0, true);
        }
        if (iMin != -1) {
            bVar.f236653c += iMin;
        }
        if (iMin != -1) {
            return iMin;
        }
        if (z16) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // g8.o
    public void c(long j16, int i16, int i17, int i18, n nVar) {
    }

    @Override // g8.o
    public void d(p pVar, int i16) {
        pVar.x(i16);
    }
}
