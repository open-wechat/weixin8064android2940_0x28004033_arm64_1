package j9;

import android.util.Pair;

/* loaded from: classes15.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f278586a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f278587b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f278588c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static int a(o oVar) {
        int iD = oVar.d(4);
        if (iD == 15) {
            return oVar.d(24);
        }
        a.a(iD < 13);
        return f278587b[iD];
    }

    public static Pair b(byte[] bArr) {
        o oVar = new o(bArr, bArr.length);
        int iD = oVar.d(5);
        if (iD == 31) {
            iD = oVar.d(6) + 32;
        }
        int iA = a(oVar);
        int iD2 = oVar.d(4);
        if (iD == 5 || iD == 29) {
            iA = a(oVar);
            int iD3 = oVar.d(5);
            if (iD3 == 31) {
                iD3 = oVar.d(6) + 32;
            }
            if (iD3 == 22) {
                iD2 = oVar.d(4);
            }
        }
        int i16 = f278588c[iD2];
        a.a(i16 != -1);
        return Pair.create(Integer.valueOf(iA), Integer.valueOf(i16));
    }
}
