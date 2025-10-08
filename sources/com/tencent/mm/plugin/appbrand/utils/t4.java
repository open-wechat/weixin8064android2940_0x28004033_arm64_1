package com.tencent.mm.plugin.appbrand.utils;

import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes8.dex */
public class t4 {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f85314a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f85315b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f85316c;

    /* renamed from: d, reason: collision with root package name */
    public int f85317d;

    /* renamed from: e, reason: collision with root package name */
    public int f85318e;

    /* renamed from: f, reason: collision with root package name */
    public int f85319f;

    /* renamed from: g, reason: collision with root package name */
    public int f85320g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f85321h;

    /* renamed from: j, reason: collision with root package name */
    public int f85323j;

    /* renamed from: i, reason: collision with root package name */
    public boolean f85322i = true;

    /* renamed from: k, reason: collision with root package name */
    public final Random f85324k = new Random();

    public static long f(byte[] bArr, int i16, int i17) {
        int i18 = i17 > 4 ? i16 + 4 : i17 + i16;
        long j16 = 0;
        while (i16 < i18) {
            j16 = (j16 << 8) | (bArr[i16] & 255);
            i16++;
        }
        return KeyboardMap.kValueMask & j16;
    }

    public final byte[] a(byte[] bArr, int i16) throws IOException {
        try {
            long jF = f(bArr, i16, 4);
            long jF2 = f(bArr, i16 + 4, 4);
            long jF3 = f(this.f85321h, 0, 4);
            long jF4 = f(this.f85321h, 4, 4);
            long jF5 = f(this.f85321h, 8, 4);
            long jF6 = f(this.f85321h, 12, 4);
            int i17 = 16;
            long j16 = 3816266640L;
            while (true) {
                int i18 = i17 - 1;
                if (i17 <= 0) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) jF);
                    dataOutputStream.writeInt((int) jF2);
                    dataOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                jF2 = (jF2 - ((((jF << 4) + jF5) ^ (jF + j16)) ^ ((jF >>> 5) + jF6))) & KeyboardMap.kValueMask;
                jF = (jF - ((((jF2 << 4) + jF3) ^ (jF2 + j16)) ^ ((jF2 >>> 5) + jF4))) & KeyboardMap.kValueMask;
                j16 = (j16 - 2654435769L) & KeyboardMap.kValueMask;
                i17 = i18;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2) throws IOException {
        int length = bArr.length;
        this.f85318e = 0;
        this.f85317d = 0;
        this.f85321h = bArr2;
        byte[] bArr3 = new byte[8];
        if (length % 8 != 0 || length < 16) {
            return null;
        }
        byte[] bArrA = a(bArr, 0);
        this.f85315b = bArrA;
        if (bArrA == null) {
            return null;
        }
        int i16 = bArrA[0] & 7;
        this.f85319f = i16;
        int i17 = (length - i16) - 10;
        if (i17 < 0) {
            return null;
        }
        for (int i18 = 0; i18 < 8; i18++) {
            bArr3[i18] = 0;
        }
        this.f85316c = new byte[i17];
        this.f85318e = 0;
        this.f85317d = 8;
        this.f85323j = 8;
        this.f85319f++;
        this.f85320g = 1;
        while (true) {
            int i19 = this.f85320g;
            if (i19 > 2) {
                int i26 = 0;
                while (i17 != 0) {
                    int i27 = this.f85319f;
                    if (i27 < 8) {
                        this.f85316c[i26] = (byte) (bArr3[(this.f85318e + 0) + i27] ^ this.f85315b[i27]);
                        i26++;
                        i17--;
                        this.f85319f = i27 + 1;
                    }
                    if (this.f85319f == 8) {
                        this.f85318e = this.f85317d - 8;
                        if (!c(bArr, 0, length)) {
                            return null;
                        }
                        bArr3 = bArr;
                    }
                }
                this.f85320g = 1;
                while (this.f85320g < 8) {
                    int i28 = this.f85319f;
                    if (i28 < 8) {
                        if ((bArr3[(this.f85318e + 0) + i28] ^ this.f85315b[i28]) != 0) {
                            return null;
                        }
                        this.f85319f = i28 + 1;
                    }
                    if (this.f85319f == 8) {
                        this.f85318e = this.f85317d;
                        if (!c(bArr, 0, length)) {
                            return null;
                        }
                        bArr3 = bArr;
                    }
                    this.f85320g++;
                }
                return this.f85316c;
            }
            int i29 = this.f85319f;
            if (i29 < 8) {
                this.f85319f = i29 + 1;
                this.f85320g = i19 + 1;
            }
            if (this.f85319f == 8) {
                if (!c(bArr, 0, length)) {
                    return null;
                }
                bArr3 = bArr;
            }
        }
    }

    public final boolean c(byte[] bArr, int i16, int i17) throws IOException {
        this.f85319f = 0;
        while (true) {
            int i18 = this.f85319f;
            if (i18 >= 8) {
                byte[] bArrA = a(this.f85315b, 0);
                this.f85315b = bArrA;
                if (bArrA == null) {
                    return false;
                }
                this.f85323j += 8;
                this.f85317d += 8;
                this.f85319f = 0;
                return true;
            }
            if (this.f85323j + i18 >= i17) {
                return true;
            }
            byte[] bArr2 = this.f85315b;
            bArr2[i18] = (byte) (bArr2[i18] ^ bArr[(this.f85317d + i16) + i18]);
            this.f85319f = i18 + 1;
        }
    }

    public byte[] d(byte[] bArr, byte[] bArr2) throws IOException {
        int i16;
        int length = bArr.length;
        byte[] bArr3 = new byte[8];
        this.f85314a = bArr3;
        this.f85315b = new byte[8];
        this.f85319f = 1;
        this.f85320g = 0;
        this.f85318e = 0;
        this.f85317d = 0;
        this.f85321h = bArr2;
        this.f85322i = true;
        int i17 = (length + 10) % 8;
        this.f85319f = i17;
        if (i17 != 0) {
            this.f85319f = 8 - i17;
        }
        this.f85316c = new byte[this.f85319f + length + 10];
        Random random = this.f85324k;
        bArr3[0] = (byte) ((random.nextInt() & 248) | this.f85319f);
        int i18 = 1;
        while (true) {
            i16 = this.f85319f;
            if (i18 > i16) {
                break;
            }
            this.f85314a[i18] = (byte) (random.nextInt() & 255);
            i18++;
        }
        this.f85319f = i16 + 1;
        for (int i19 = 0; i19 < 8; i19++) {
            this.f85315b[i19] = 0;
        }
        this.f85320g = 1;
        while (this.f85320g <= 2) {
            int i26 = this.f85319f;
            if (i26 < 8) {
                byte[] bArr4 = this.f85314a;
                this.f85319f = i26 + 1;
                bArr4[i26] = (byte) (random.nextInt() & 255);
                this.f85320g++;
            }
            if (this.f85319f == 8) {
                e();
            }
        }
        int i27 = 0;
        while (length > 0) {
            int i28 = this.f85319f;
            if (i28 < 8) {
                byte[] bArr5 = this.f85314a;
                this.f85319f = i28 + 1;
                bArr5[i28] = bArr[i27];
                length--;
                i27++;
            }
            if (this.f85319f == 8) {
                e();
            }
        }
        this.f85320g = 1;
        while (true) {
            int i29 = this.f85320g;
            if (i29 > 7) {
                return this.f85316c;
            }
            int i36 = this.f85319f;
            if (i36 < 8) {
                byte[] bArr6 = this.f85314a;
                this.f85319f = i36 + 1;
                bArr6[i36] = 0;
                this.f85320g = i29 + 1;
            }
            if (this.f85319f == 8) {
                e();
            }
        }
    }

    public final void e() throws IOException {
        byte[] byteArray;
        this.f85319f = 0;
        while (true) {
            int i16 = this.f85319f;
            if (i16 >= 8) {
                break;
            }
            if (this.f85322i) {
                byte[] bArr = this.f85314a;
                bArr[i16] = (byte) (bArr[i16] ^ this.f85315b[i16]);
            } else {
                byte[] bArr2 = this.f85314a;
                bArr2[i16] = (byte) (bArr2[i16] ^ this.f85316c[this.f85318e + i16]);
            }
            this.f85319f = i16 + 1;
        }
        byte[] bArr3 = this.f85314a;
        try {
            long jF = f(bArr3, 0, 4);
            long jF2 = f(bArr3, 4, 4);
            long jF3 = f(this.f85321h, 0, 4);
            long jF4 = f(this.f85321h, 4, 4);
            long jF5 = f(this.f85321h, 8, 4);
            long jF6 = f(this.f85321h, 12, 4);
            int i17 = 16;
            long j16 = 0;
            while (true) {
                int i18 = i17 - 1;
                if (i17 <= 0) {
                    break;
                }
                j16 = (j16 + 2654435769L) & KeyboardMap.kValueMask;
                jF = (jF + ((((jF2 << 4) + jF3) ^ (jF2 + j16)) ^ ((jF2 >>> 5) + jF4))) & KeyboardMap.kValueMask;
                jF2 = (jF2 + ((((jF << 4) + jF5) ^ (jF + j16)) ^ ((jF >>> 5) + jF6))) & KeyboardMap.kValueMask;
                i17 = i18;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt((int) jF);
            dataOutputStream.writeInt((int) jF2);
            dataOutputStream.close();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            byteArray = null;
        }
        System.arraycopy(byteArray, 0, this.f85316c, this.f85317d, 8);
        this.f85319f = 0;
        while (true) {
            int i19 = this.f85319f;
            if (i19 >= 8) {
                System.arraycopy(this.f85314a, 0, this.f85315b, 0, 8);
                int i26 = this.f85317d;
                this.f85318e = i26;
                this.f85317d = i26 + 8;
                this.f85319f = 0;
                this.f85322i = false;
                return;
            }
            byte[] bArr4 = this.f85316c;
            int i27 = this.f85317d + i19;
            bArr4[i27] = (byte) (bArr4[i27] ^ this.f85315b[i19]);
            this.f85319f = i19 + 1;
        }
    }
}
