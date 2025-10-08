package a9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import j9.d0;
import j9.o;

/* loaded from: classes15.dex */
public final class j {

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f1681h = {0, 7, 8, 15};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f1682i = {0, 119, -120, -1};

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f1683j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f1684a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f1685b;

    /* renamed from: c, reason: collision with root package name */
    public final Canvas f1686c;

    /* renamed from: d, reason: collision with root package name */
    public final c f1687d;

    /* renamed from: e, reason: collision with root package name */
    public final b f1688e;

    /* renamed from: f, reason: collision with root package name */
    public final i f1689f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f1690g;

    public j(int i16, int i17) {
        Paint paint = new Paint();
        this.f1684a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f1685b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f1686c = new Canvas();
        this.f1687d = new c(719, 575, 0, 719, 0, 575);
        this.f1688e = new b(0, new int[]{0, -1, -16777216, -8421505}, a(), b());
        this.f1689f = new i(i16, i17);
    }

    public static int[] a() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i16 = 1; i16 < 16; i16++) {
            if (i16 < 8) {
                iArr[i16] = c(255, (i16 & 1) != 0 ? 255 : 0, (i16 & 2) != 0 ? 255 : 0, (i16 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i16] = c(255, (i16 & 1) != 0 ? 127 : 0, (i16 & 2) != 0 ? 127 : 0, (i16 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] b() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i16 = 0; i16 < 256; i16++) {
            if (i16 < 8) {
                iArr[i16] = c(63, (i16 & 1) != 0 ? 255 : 0, (i16 & 2) != 0 ? 255 : 0, (i16 & 4) == 0 ? 0 : 255);
            } else {
                int i17 = i16 & 136;
                if (i17 == 0) {
                    iArr[i16] = c(255, ((i16 & 1) != 0 ? 85 : 0) + ((i16 & 16) != 0 ? 170 : 0), ((i16 & 2) != 0 ? 85 : 0) + ((i16 & 32) != 0 ? 170 : 0), ((i16 & 4) == 0 ? 0 : 85) + ((i16 & 64) == 0 ? 0 : 170));
                } else if (i17 == 8) {
                    iArr[i16] = c(127, ((i16 & 1) != 0 ? 85 : 0) + ((i16 & 16) != 0 ? 170 : 0), ((i16 & 2) != 0 ? 85 : 0) + ((i16 & 32) != 0 ? 170 : 0), ((i16 & 4) == 0 ? 0 : 85) + ((i16 & 64) == 0 ? 0 : 170));
                } else if (i17 == 128) {
                    iArr[i16] = c(255, ((i16 & 1) != 0 ? 43 : 0) + 127 + ((i16 & 16) != 0 ? 85 : 0), ((i16 & 2) != 0 ? 43 : 0) + 127 + ((i16 & 32) != 0 ? 85 : 0), ((i16 & 4) == 0 ? 0 : 43) + 127 + ((i16 & 64) == 0 ? 0 : 85));
                } else if (i17 == 136) {
                    iArr[i16] = c(255, ((i16 & 1) != 0 ? 43 : 0) + ((i16 & 16) != 0 ? 85 : 0), ((i16 & 2) != 0 ? 43 : 0) + ((i16 & 32) != 0 ? 85 : 0), ((i16 & 4) == 0 ? 0 : 43) + ((i16 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int c(int i16, int i17, int i18, int i19) {
        return (i16 << 24) | (i17 << 16) | (i18 << 8) | i19;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e8 A[LOOP:3: B:87:0x0155->B:122:0x01e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(byte[] r21, int[] r22, int r23, int r24, int r25, android.graphics.Paint r26, android.graphics.Canvas r27) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a9.j.d(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static b e(o oVar, int i16) {
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int i17 = 8;
        int iD5 = oVar.d(8);
        oVar.f(8);
        int i18 = i16 - 2;
        int i19 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] iArrA = a();
        int[] iArrB = b();
        while (i18 > 0) {
            int iD6 = oVar.d(i17);
            int iD7 = oVar.d(i17);
            int i26 = i18 - 2;
            int[] iArr2 = (iD7 & 128) != 0 ? iArr : (iD7 & 64) != 0 ? iArrA : iArrB;
            if ((iD7 & 1) != 0) {
                iD3 = oVar.d(i17);
                iD4 = oVar.d(i17);
                iD = oVar.d(i17);
                iD2 = oVar.d(i17);
                i18 = i26 - 4;
            } else {
                int iD8 = oVar.d(6) << 2;
                int iD9 = oVar.d(4) << 4;
                i18 = i26 - 2;
                iD = oVar.d(4) << 4;
                iD2 = oVar.d(2) << 6;
                iD3 = iD8;
                iD4 = iD9;
            }
            if (iD3 == 0) {
                iD4 = i19;
                iD = iD4;
                iD2 = 255;
            }
            int i27 = iD5;
            double d16 = iD3;
            double d17 = iD4 - 128;
            double d18 = iD - 128;
            int i28 = d0.f278579a;
            iArr2[iD6] = c((byte) (255 - (iD2 & 255)), Math.max(0, Math.min((int) (d16 + (1.402d * d17)), 255)), Math.max(0, Math.min((int) ((d16 - (0.34414d * d18)) - (d17 * 0.71414d)), 255)), Math.max(0, Math.min((int) (d16 + (d18 * 1.772d)), 255)));
            iArrB = iArrB;
            i19 = 0;
            iD5 = i27;
            i17 = 8;
        }
        return new b(iD5, iArr, iArrA, iArrB);
    }

    public static d f(o oVar) {
        byte[] bArr;
        int iD = oVar.d(16);
        oVar.f(4);
        int iD2 = oVar.d(2);
        boolean zC = oVar.c();
        oVar.f(1);
        byte[] bArr2 = null;
        if (iD2 != 1) {
            if (iD2 == 0) {
                int iD3 = oVar.d(16);
                int iD4 = oVar.d(16);
                if (iD3 > 0) {
                    bArr2 = new byte[iD3];
                    j9.a.d(oVar.f278619c == 0);
                    System.arraycopy(oVar.f278617a, oVar.f278618b, bArr2, 0, iD3);
                    oVar.f278618b += iD3;
                    oVar.a();
                }
                if (iD4 > 0) {
                    bArr = new byte[iD4];
                    j9.a.d(oVar.f278619c == 0);
                    System.arraycopy(oVar.f278617a, oVar.f278618b, bArr, 0, iD4);
                    oVar.f278618b += iD4;
                    oVar.a();
                }
            }
            return new d(iD, zC, bArr2, bArr);
        }
        oVar.f(oVar.d(8) * 16);
        bArr = bArr2;
        return new d(iD, zC, bArr2, bArr);
    }
}
