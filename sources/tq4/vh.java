package tq4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.protocal.MMProtocalJni;
import java.nio.charset.Charset;

/* loaded from: classes11.dex */
public class vh extends pg implements ng {

    /* renamed from: b */
    public byte[] f366684b;

    /* renamed from: f */
    public byte[] f366688f;

    /* renamed from: g */
    public byte[] f366689g;

    /* renamed from: c */
    public String f366685c = null;

    /* renamed from: d */
    public byte[] f366686d = null;

    /* renamed from: e */
    public int f366687e = 0;

    /* renamed from: a */
    public long f366683a = 7;

    public String a() {
        byte[] bArr = this.f366686d;
        if (bArr == null) {
            return "";
        }
        if (this.f366685c == null) {
            byte[] bArrAesDecrypt = MMProtocalJni.aesDecrypt(this.f366684b, bArr);
            if (com.tencent.mm.sdk.platformtools.x8.M0(bArrAesDecrypt)) {
                return "";
            }
            this.f366685c = new String(bArrAesDecrypt, Charset.forName(rv.f32703b));
        }
        return this.f366685c;
    }

    @Override // tq4.ng
    public int fromProtoBuf(byte[] bArr) {
        if (bArr == null || bArr.length < 12) {
            StringBuilder sb6 = new StringBuilder("dksynccheck err resp buf:");
            sb6.append(bArr == null ? -1 : bArr.length);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSyncCheck", sb6.toString(), null);
            return -1;
        }
        this.f366683a = (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16) | ((bArr[0] & 255) << 24);
        int i16 = (bArr[7] & 255) | ((bArr[6] & 255) << 8) | ((bArr[5] & 255) << 16) | ((bArr[4] & 255) << 24);
        int i17 = (bArr[11] & 255) | ((bArr[10] & 255) << 8) | ((bArr[9] & 255) << 16) | ((bArr[8] & 255) << 24);
        if (i16 == -3002) {
            if (i17 != bArr.length - 12 && i17 != (bArr.length - 12) - 16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSyncCheck", " the key len is invalid keyLen:%d, bufLen:%d", Integer.valueOf(i17), Integer.valueOf(bArr.length));
                return -1;
            }
            if (i17 == (bArr.length - 12) - 16) {
                byte[] bArr2 = new byte[16];
                this.f366686d = bArr2;
                System.arraycopy(bArr, bArr.length - 16, bArr2, 0, 16);
            }
            byte[] bArr3 = new byte[i17];
            this.f366684b = bArr3;
            System.arraycopy(bArr, 12, bArr3, 0, i17);
            return i16;
        }
        this.f366685c = "";
        int i18 = i17 + 12;
        if (bArr.length > i18) {
            this.f366687e = (bArr[i17 + 15] & 255) | ((bArr[i17 + 14] & 255) << 8) | ((bArr[i17 + 13] & 255) << 16) | ((bArr[i18] & 255) << 24);
            byte[] bArr4 = new byte[32];
            this.f366688f = bArr4;
            System.arraycopy(bArr, i17 + 16, bArr4, 0, 32);
            int i19 = (bArr[i17 + 51] & 255) | ((bArr[i17 + 50] & 255) << 8) | ((bArr[i17 + 49] & 255) << 16) | ((bArr[i17 + 48] & 255) << 24);
            this.f366689g = new byte[0];
            if (i19 > 0) {
                byte[] bArr5 = new byte[i19];
                this.f366689g = bArr5;
                System.arraycopy(bArr, i17 + 52, bArr5, 0, i19);
            }
        }
        return i16;
    }

    @Override // tq4.pg
    public int getCmdId() {
        return 1000000205;
    }

    @Override // tq4.pg, tq4.ng
    public boolean isRawData() {
        return true;
    }
}
