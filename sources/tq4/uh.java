package tq4;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes11.dex */
public class uh extends og implements mg {

    /* renamed from: b */
    public int f366674b;

    /* renamed from: c */
    public int f366675c;

    /* renamed from: e */
    public byte[] f366677e;

    /* renamed from: f */
    public byte[] f366678f;

    /* renamed from: g */
    public int f366679g;

    /* renamed from: h */
    public byte[] f366680h;

    /* renamed from: a */
    public byte[] f366673a = new byte[0];

    /* renamed from: d */
    public int f366676d = 0;

    @Override // tq4.og
    public int getCmdId() {
        return 205;
    }

    @Override // tq4.mg
    public int getFuncId() {
        return 0;
    }

    @Override // tq4.og
    public boolean getShortSupport() {
        return false;
    }

    @Override // tq4.og, tq4.mg
    public boolean isRawData() {
        return true;
    }

    @Override // tq4.og
    public void setUin(int i16) {
        this.f366676d = i16;
    }

    @Override // tq4.mg
    public byte[] toProtoBuf() {
        int i16;
        byte[] bArr;
        byte[] bArr2 = this.f366673a;
        if (bArr2 != null) {
            int length = bArr2.length;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (this.f366676d == 0 || com.tencent.mm.sdk.platformtools.x8.M0(this.f366673a)) {
            return new byte[0];
        }
        int i17 = this.f366676d;
        byte[] bArr3 = this.f366673a;
        int length2 = (((i17 >> 13) & 524287) | (bArr3.length << 19)) ^ 1442968193;
        int length3 = ((i17 << 19) | (524287 & (bArr3.length >> 13))) ^ 1442968193;
        byte[] bArr4 = new byte[bArr3.length + 32];
        byte[] bArr5 = this.f366678f;
        if (bArr5 == null || bArr5.length != 32) {
            i16 = 0;
        } else {
            int i18 = this.f366679g;
            i16 = i18 + 36;
            bArr4 = new byte[bArr3.length + 32 + 32 + 4 + i18];
        }
        int length4 = this.f366673a.length;
        bArr4[0] = (byte) ((length2 >> 24) & 255);
        bArr4[1] = (byte) ((length2 >> 16) & 255);
        bArr4[2] = (byte) ((length2 >> 8) & 255);
        bArr4[3] = (byte) (length2 & 255);
        bArr4[4] = (byte) ((length3 >> 24) & 255);
        bArr4[5] = (byte) ((length3 >> 16) & 255);
        bArr4[6] = (byte) ((length3 >> 8) & 255);
        bArr4[7] = (byte) (length3 & 255);
        byte[] bArr6 = this.f366673a;
        System.arraycopy(bArr6, 0, bArr4, 8, bArr6.length);
        int i19 = lf.f366626g;
        bArr4[(bArr4.length - 24) - i16] = (byte) ((i19 >> 24) & 255);
        bArr4[(bArr4.length - 23) - i16] = (byte) ((i19 >> 16) & 255);
        bArr4[(bArr4.length - 22) - i16] = (byte) ((i19 >> 8) & 255);
        bArr4[(bArr4.length - 21) - i16] = (byte) (i19 & 255);
        String string = Locale.getDefault().toString();
        if (string.length() > 8) {
            string = string.substring(0, 8);
        }
        byte[] bytes = string.getBytes();
        System.arraycopy(bytes, 0, bArr4, (bArr4.length - 20) - i16, bytes.length);
        Arrays.toString(bytes);
        bArr4[(bArr4.length - 12) - i16] = 0;
        bArr4[(bArr4.length - 11) - i16] = 0;
        bArr4[(bArr4.length - 10) - i16] = 0;
        bArr4[(bArr4.length - 9) - i16] = 2;
        int length5 = (bArr4.length - 8) - i16;
        int i26 = this.f366674b;
        bArr4[length5] = (byte) ((i26 >> 24) & 255);
        bArr4[(bArr4.length - 7) - i16] = (byte) ((i26 >> 16) & 255);
        bArr4[(bArr4.length - 6) - i16] = (byte) ((i26 >> 8) & 255);
        bArr4[(bArr4.length - 5) - i16] = (byte) (i26 & 255);
        int length6 = (bArr4.length - 4) - i16;
        int i27 = this.f366675c;
        bArr4[length6] = (byte) ((i27 >> 24) & 255);
        bArr4[(bArr4.length - 3) - i16] = (byte) ((i27 >> 16) & 255);
        bArr4[(bArr4.length - 2) - i16] = (byte) ((i27 >> 8) & 255);
        bArr4[(bArr4.length - 1) - i16] = (byte) (i27 & 255);
        byte[] bArr7 = this.f366678f;
        if (bArr7 != null && bArr7.length == 32) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSyncCheck", "copy networkid " + this.f366678f.length + " " + this.f366679g, null);
            byte[] bArr8 = this.f366678f;
            System.arraycopy(bArr8, 0, bArr4, this.f366673a.length + 32, bArr8.length);
            int length7 = bArr4.length;
            int i28 = this.f366679g;
            bArr4[(length7 - i28) - 4] = (byte) ((i28 >> 24) & 255);
            bArr4[(bArr4.length - i28) - 3] = (byte) ((i28 >> 16) & 255);
            bArr4[(bArr4.length - i28) - 2] = (byte) ((i28 >> 8) & 255);
            bArr4[(bArr4.length - i28) - 1] = (byte) (i28 & 255);
            if (i28 > 0 && (bArr = this.f366680h) != null && bArr.length == i28) {
                System.arraycopy(bArr, 0, bArr4, this.f366673a.length + 32 + this.f366678f.length + 4, bArr.length);
            }
        }
        Arrays.toString(bArr4);
        this.f366677e = rj.k.h(bArr4);
        return bArr4;
    }
}
