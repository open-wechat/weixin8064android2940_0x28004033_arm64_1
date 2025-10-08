package ol5;

import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes15.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f320615a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f320616b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f320617c;

    /* renamed from: d, reason: collision with root package name */
    public int f320618d;

    /* renamed from: e, reason: collision with root package name */
    public int f320619e;

    /* renamed from: f, reason: collision with root package name */
    public int f320620f;

    /* renamed from: g, reason: collision with root package name */
    public int f320621g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f320622h;

    /* renamed from: j, reason: collision with root package name */
    public int f320624j;

    /* renamed from: i, reason: collision with root package name */
    public boolean f320623i = true;

    /* renamed from: k, reason: collision with root package name */
    public final Random f320625k = new Random();

    public static long d(byte[] bArr, int i16, int i17) {
        int i18 = i17 > 8 ? i16 + 8 : i17 + i16;
        long j16 = 0;
        while (i16 < i18) {
            j16 = (j16 << 8) | (bArr[i16] & 255);
            i16++;
        }
        return (KeyboardMap.kValueMask & j16) | (j16 >>> 32);
    }

    public final byte[] a(byte[] bArr, int i16) throws IOException {
        try {
            long jD = d(bArr, i16, 4);
            long jD2 = d(bArr, i16 + 4, 4);
            long jD3 = d(this.f320622h, 0, 4);
            long jD4 = d(this.f320622h, 4, 4);
            long jD5 = d(this.f320622h, 8, 4);
            long jD6 = d(this.f320622h, 12, 4);
            int i17 = 16;
            long j16 = 3816266640L;
            while (true) {
                int i18 = i17 - 1;
                if (i17 <= 0) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) jD);
                    dataOutputStream.writeInt((int) jD2);
                    dataOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                jD2 = (jD2 - ((((jD << 4) + jD5) ^ (jD + j16)) ^ ((jD >>> 5) + jD6))) & KeyboardMap.kValueMask;
                jD = (jD - ((((jD2 << 4) + jD3) ^ (jD2 + j16)) ^ ((jD2 >>> 5) + jD4))) & KeyboardMap.kValueMask;
                j16 = (j16 - 2654435769L) & KeyboardMap.kValueMask;
                i17 = i18;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public final boolean b(byte[] bArr, int i16, int i17) throws IOException {
        this.f320620f = 0;
        while (true) {
            int i18 = this.f320620f;
            if (i18 >= 8) {
                byte[] bArrA = a(this.f320616b, 0);
                this.f320616b = bArrA;
                if (bArrA == null) {
                    return false;
                }
                this.f320624j += 8;
                this.f320618d += 8;
                this.f320620f = 0;
                return true;
            }
            if (this.f320624j + i18 >= i17) {
                return true;
            }
            byte[] bArr2 = this.f320616b;
            bArr2[i18] = (byte) (bArr2[i18] ^ bArr[(this.f320618d + i16) + i18]);
            this.f320620f = i18 + 1;
        }
    }

    public final void c() throws IOException {
        byte[] byteArray;
        this.f320620f = 0;
        while (true) {
            int i16 = this.f320620f;
            if (i16 >= 8) {
                break;
            }
            if (this.f320623i) {
                byte[] bArr = this.f320615a;
                bArr[i16] = (byte) (bArr[i16] ^ this.f320616b[i16]);
            } else {
                byte[] bArr2 = this.f320615a;
                bArr2[i16] = (byte) (bArr2[i16] ^ this.f320617c[this.f320619e + i16]);
            }
            this.f320620f = i16 + 1;
        }
        byte[] bArr3 = this.f320615a;
        try {
            long jD = d(bArr3, 0, 4);
            long jD2 = d(bArr3, 4, 4);
            long jD3 = d(this.f320622h, 0, 4);
            long jD4 = d(this.f320622h, 4, 4);
            long jD5 = d(this.f320622h, 8, 4);
            long jD6 = d(this.f320622h, 12, 4);
            int i17 = 16;
            long j16 = 0;
            while (true) {
                int i18 = i17 - 1;
                if (i17 <= 0) {
                    break;
                }
                j16 = (j16 + 2654435769L) & KeyboardMap.kValueMask;
                jD = (jD + ((((jD2 << 4) + jD3) ^ (jD2 + j16)) ^ ((jD2 >>> 5) + jD4))) & KeyboardMap.kValueMask;
                jD2 = (jD2 + ((((jD << 4) + jD5) ^ (jD + j16)) ^ ((jD >>> 5) + jD6))) & KeyboardMap.kValueMask;
                i17 = i18;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt((int) jD);
            dataOutputStream.writeInt((int) jD2);
            dataOutputStream.close();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            byteArray = null;
        }
        System.arraycopy(byteArray, 0, this.f320617c, this.f320618d, 8);
        this.f320620f = 0;
        while (true) {
            int i19 = this.f320620f;
            if (i19 >= 8) {
                System.arraycopy(this.f320615a, 0, this.f320616b, 0, 8);
                int i26 = this.f320618d;
                this.f320619e = i26;
                this.f320618d = i26 + 8;
                this.f320620f = 0;
                this.f320623i = false;
                return;
            }
            byte[] bArr4 = this.f320617c;
            int i27 = this.f320618d + i19;
            bArr4[i27] = (byte) (bArr4[i27] ^ this.f320616b[i19]);
            this.f320620f = i19 + 1;
        }
    }
}
