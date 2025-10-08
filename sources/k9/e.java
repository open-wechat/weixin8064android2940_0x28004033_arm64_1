package k9;

import c8.x;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f287734a;

    /* renamed from: b, reason: collision with root package name */
    public final int f287735b;

    public e(List list, int i16) {
        this.f287734a = list;
        this.f287735b = i16;
    }

    public static e a(j9.p pVar) throws x {
        try {
            pVar.x(21);
            int iM = pVar.m() & 3;
            int iM2 = pVar.m();
            int i16 = pVar.f278622b;
            int i17 = 0;
            for (int i18 = 0; i18 < iM2; i18++) {
                pVar.x(1);
                int iR = pVar.r();
                for (int i19 = 0; i19 < iR; i19++) {
                    int iR2 = pVar.r();
                    i17 += iR2 + 4;
                    pVar.x(iR2);
                }
            }
            pVar.w(i16);
            byte[] bArr = new byte[i17];
            int i26 = 0;
            for (int i27 = 0; i27 < iM2; i27++) {
                pVar.x(1);
                int iR3 = pVar.r();
                for (int i28 = 0; i28 < iR3; i28++) {
                    int iR4 = pVar.r();
                    System.arraycopy(j9.n.f278613a, 0, bArr, i26, 4);
                    int i29 = i26 + 4;
                    System.arraycopy(pVar.f278621a, pVar.f278622b, bArr, i29, iR4);
                    i26 = i29 + iR4;
                    pVar.x(iR4);
                }
            }
            return new e(i17 == 0 ? null : Collections.singletonList(bArr), iM + 1);
        } catch (ArrayIndexOutOfBoundsException e16) {
            throw new x("Error parsing HEVC config", e16);
        }
    }
}
