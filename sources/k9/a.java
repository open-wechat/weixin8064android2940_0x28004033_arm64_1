package k9;

import c8.x;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List f287720a;

    /* renamed from: b, reason: collision with root package name */
    public final int f287721b;

    /* renamed from: c, reason: collision with root package name */
    public final int f287722c;

    /* renamed from: d, reason: collision with root package name */
    public final int f287723d;

    /* renamed from: e, reason: collision with root package name */
    public final float f287724e;

    public a(List list, int i16, int i17, int i18, float f16) {
        this.f287720a = list;
        this.f287721b = i16;
        this.f287722c = i17;
        this.f287723d = i18;
        this.f287724e = f16;
    }

    public static a a(j9.p pVar) throws x {
        byte[] bArr;
        int i16;
        int i17;
        float f16;
        try {
            pVar.x(4);
            int iM = (pVar.m() & 3) + 1;
            if (iM == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM2 = pVar.m() & 31;
            int i18 = 0;
            while (true) {
                bArr = j9.e.f278586a;
                if (i18 >= iM2) {
                    break;
                }
                int iR = pVar.r();
                int i19 = pVar.f278622b;
                pVar.x(iR);
                byte[] bArr2 = pVar.f278621a;
                byte[] bArr3 = new byte[iR + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i19, bArr3, 4, iR);
                arrayList.add(bArr3);
                i18++;
            }
            int iM3 = pVar.m();
            for (int i26 = 0; i26 < iM3; i26++) {
                int iR2 = pVar.r();
                int i27 = pVar.f278622b;
                pVar.x(iR2);
                byte[] bArr4 = pVar.f278621a;
                byte[] bArr5 = new byte[iR2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i27, bArr5, 4, iR2);
                arrayList.add(bArr5);
            }
            if (iM2 > 0) {
                j9.m mVarD = j9.n.d((byte[]) arrayList.get(0), iM, ((byte[]) arrayList.get(0)).length);
                int i28 = mVarD.f278604b;
                int i29 = mVarD.f278605c;
                f16 = mVarD.f278606d;
                i16 = i28;
                i17 = i29;
            } else {
                i16 = -1;
                i17 = -1;
                f16 = 1.0f;
            }
            return new a(arrayList, iM, i16, i17, f16);
        } catch (ArrayIndexOutOfBoundsException e16) {
            throw new x("Error parsing AVC config", e16);
        }
    }
}
