package ny0;

import iy0.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.zip.ZipException;

/* loaded from: classes10.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Comparator f315298a = new b();

    public static List a(h hVar) throws IOException {
        int iMin = (int) Math.min(32768, hVar.f275077h);
        byte[] bArr = new byte[iMin];
        long j16 = iMin;
        long j17 = hVar.f275077h - j16;
        hVar.a(j17, j16);
        int i16 = 0;
        d.d(hVar, bArr, 0, iMin);
        int i17 = iMin - 1;
        int i18 = 0;
        while (true) {
            if (i17 < 0) {
                i17 = -1;
                break;
            }
            i18 = (i18 << 8) | bArr[i17];
            if (i18 == 101010256) {
                break;
            }
            i17--;
        }
        long j18 = i17 == -1 ? -1L : j17 + i17;
        if (j18 == -1) {
            throw new ZipException("EOCD record not found in last 32k of archive, giving up");
        }
        hVar.a(j18, hVar.f275077h - j18);
        if (((int) d.b(hVar)) != 101010256) {
            throw new ZipException("Bad eocd header");
        }
        d.e(hVar, 6L);
        int iA = d.a(hVar);
        if (iA == 65535) {
            throw new ZipException("No support for zip64");
        }
        long jB = d.b(hVar);
        long jB2 = d.b(hVar);
        hVar.a(jB2, jB);
        ArrayList arrayList = new ArrayList(iA);
        int i19 = 0;
        while (i19 < iA) {
            if (((int) d.b(hVar)) != 33639248) {
                throw new ZipException("Bad central directory header");
            }
            d.e(hVar, 4L);
            int iA2 = d.a(hVar);
            int iA3 = d.a(hVar);
            d.e(hVar, 4L);
            long jB3 = d.b(hVar);
            long jB4 = d.b(hVar);
            long jB5 = d.b(hVar);
            int iA4 = d.a(hVar);
            int iA5 = d.a(hVar);
            int iA6 = d.a(hVar);
            long j19 = jB2;
            d.e(hVar, 8L);
            long jB6 = d.b(hVar);
            byte[] bArr2 = new byte[iA4];
            d.d(hVar, bArr2, 0, iA4);
            d.e(hVar, iA5 + iA6);
            boolean z16 = (iA2 & 1024) != 0;
            arrayList.add(new jy0.a(iA3, jB3, jB4, jB5, jy0.a.a(bArr2, z16), z16, jB6));
            i19++;
            jB2 = j19;
        }
        long j26 = jB2;
        Collections.sort(arrayList, f315298a);
        while (i16 < arrayList.size()) {
            jy0.a aVar = (jy0.a) arrayList.get(i16);
            long j27 = i16 < arrayList.size() - 1 ? ((jy0.a) arrayList.get(i16 + 1)).f284630g : j26;
            long j28 = aVar.f284630g;
            hVar.a(j28, j27 - j28);
            if (((int) d.b(hVar)) != 67324752) {
                throw new ZipException("Bad local entry header");
            }
            d.e(hVar, 22);
            aVar.f284631h = aVar.f284630g + d.a(hVar) + 30 + d.a(hVar);
            i16++;
        }
        return arrayList;
    }
}
