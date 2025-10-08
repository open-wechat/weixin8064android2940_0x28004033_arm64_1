package ez0;

import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public class p extends a {

    /* renamed from: w */
    public g f224685w;

    /* renamed from: x */
    public d f224686x;

    public void b(RandomAccessFile randomAccessFile, byte[] bArr) throws IOException {
        long jA = a() - 8;
        while (jA > 0) {
            try {
                int i16 = randomAccessFile.read(bArr);
                int iE = c.e(bArr, 0);
                int iE2 = c.e(bArr, 4);
                jA -= iE;
                if (iE2 == a.f224618l) {
                    d dVar = (d) h.a(iE, iE2, randomAccessFile.getFilePointer() - i16, 0L);
                    this.f224686x = dVar;
                    dVar.b(randomAccessFile, bArr);
                } else if (iE2 == a.f224615i) {
                    g gVar = (g) h.a(iE, iE2, randomAccessFile.getFilePointer() - i16, 0L);
                    this.f224685w = gVar;
                    gVar.b(randomAccessFile, bArr);
                } else if (!c.h(randomAccessFile, iE - 8)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
    }
}
