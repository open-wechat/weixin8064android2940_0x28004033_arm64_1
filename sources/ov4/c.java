package ov4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.zip.ZipException;

/* loaded from: classes10.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Comparator f322697a = new b();

    public static List a(nv4.a aVar) throws IOException {
        int iMin = (int) Math.min(32768, aVar.f314835h);
        byte[] bArr = new byte[iMin];
        long j16 = iMin;
        long j17 = aVar.f314835h - j16;
        aVar.a(j17, j16);
        int i16 = 0;
        d.d(aVar, bArr, 0, iMin);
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
        aVar.a(j18, aVar.f314835h - j18);
        if (((int) d.b(aVar)) != 101010256) {
            throw new ZipException("Bad eocd header");
        }
        d.e(aVar, 6L);
        int iA = d.a(aVar);
        if (iA == 65535) {
            throw new ZipException("No support for zip64");
        }
        long jB = d.b(aVar);
        long jB2 = d.b(aVar);
        aVar.a(jB2, jB);
        ArrayList arrayList = new ArrayList(iA);
        int i19 = 0;
        while (i19 < iA) {
            if (((int) d.b(aVar)) != 33639248) {
                throw new ZipException("Bad central directory header");
            }
            d.e(aVar, 4L);
            int iA2 = d.a(aVar);
            int iA3 = d.a(aVar);
            d.e(aVar, 4L);
            long jB3 = d.b(aVar);
            long jB4 = d.b(aVar);
            long jB5 = d.b(aVar);
            int iA4 = d.a(aVar);
            int iA5 = d.a(aVar);
            int iA6 = d.a(aVar);
            long j19 = jB2;
            d.e(aVar, 8L);
            long jB6 = d.b(aVar);
            byte[] bArr2 = new byte[iA4];
            d.d(aVar, bArr2, 0, iA4);
            d.e(aVar, iA5 + iA6);
            arrayList.add(new a(iA3, jB3, jB4, jB5, bArr2, (iA2 & 1024) != 0, jB6, false));
            i19++;
            jB2 = j19;
        }
        long j26 = jB2;
        Collections.sort(arrayList, f322697a);
        while (i16 < arrayList.size()) {
            a aVar2 = (a) arrayList.get(i16);
            long j27 = i16 < arrayList.size() - 1 ? ((a) arrayList.get(i16 + 1)).f322694g : j26;
            long j28 = aVar2.f322694g;
            aVar.a(j28, j27 - j28);
            if (((int) d.b(aVar)) != 67324752) {
                throw new ZipException("Bad local entry header");
            }
            d.e(aVar, 22);
            aVar2.f322695h = aVar2.f322694g + d.a(aVar) + 30 + d.a(aVar);
            i16++;
        }
        return arrayList;
    }
}
