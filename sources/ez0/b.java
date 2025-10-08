package ez0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public long f224633a = -1;

    /* renamed from: b, reason: collision with root package name */
    public long f224634b = -1;

    /* renamed from: c, reason: collision with root package name */
    public a f224635c = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ez0.b.a(java.lang.String):long");
    }

    public final a b(InputStream inputStream, long j16) throws IOException {
        b bVar;
        long jF;
        long j17;
        a aVar = null;
        if (inputStream == null || j16 < 0) {
            m2.s("MicroMsg.AtomParsers", "find Moov Atom, but parameter is error.", null);
            return null;
        }
        int i16 = 0;
        try {
            if (inputStream.skip(j16) < j16) {
                return null;
            }
            int i17 = 8;
            byte[] bArr = new byte[8];
            int i18 = inputStream.read(bArr, 0, 8);
            long j18 = j16;
            while (i18 >= i17) {
                int iE = c.e(bArr, i16);
                int iE2 = c.e(bArr, 4);
                if (iE != 1) {
                    bVar = this;
                    jF = 0;
                } else {
                    if (inputStream.read(bArr, i16, i17) < i17) {
                        return aVar;
                    }
                    bVar = this;
                    jF = c.f(bArr, i16);
                }
                bVar.f224635c = aVar;
                a aVar2 = new a(iE, j18, iE2, jF);
                try {
                    if (!(iE2 == a.f224612f)) {
                        if (!(iE == 0)) {
                            if (iE > 1) {
                                j17 = iE - 8;
                                j18 += iE;
                            } else if (jF > 0) {
                                j17 = (jF - 8) - 8;
                                j18 += jF;
                            }
                            if (inputStream.skip(j17) >= j17) {
                                i18 = inputStream.read(bArr, 0, 8);
                                i17 = 8;
                                aVar = aVar2;
                                i16 = 0;
                            }
                        }
                    }
                    return aVar2;
                } catch (Exception e16) {
                    e = e16;
                    aVar = aVar2;
                    m2.n("MicroMsg.AtomParsers", e, "", new Object[0]);
                    return aVar;
                }
            }
            return aVar;
        } catch (Exception e17) {
            e = e17;
        }
    }
}
