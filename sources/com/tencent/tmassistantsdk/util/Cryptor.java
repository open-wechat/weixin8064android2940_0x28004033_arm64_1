package com.tencent.tmassistantsdk.util;

import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes11.dex */
public class Cryptor {
    protected int contextStart;
    protected int crypt;
    protected byte[] key;
    protected byte[] out;
    protected int padding;
    protected byte[] plain;
    protected int pos;
    protected int preCrypt;
    protected byte[] prePlain;
    protected boolean header = true;
    protected Random random = new Random();

    private byte[] decipher(byte[] bArr, int i16) throws IOException {
        try {
            long unsignedInt = getUnsignedInt(bArr, i16, 4);
            long unsignedInt2 = getUnsignedInt(bArr, i16 + 4, 4);
            long unsignedInt3 = getUnsignedInt(this.key, 0, 4);
            long unsignedInt4 = getUnsignedInt(this.key, 4, 4);
            long unsignedInt5 = getUnsignedInt(this.key, 8, 4);
            long unsignedInt6 = getUnsignedInt(this.key, 12, 4);
            int i17 = 16;
            long j16 = 3816266640L;
            while (true) {
                int i18 = i17 - 1;
                if (i17 <= 0) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) unsignedInt);
                    dataOutputStream.writeInt((int) unsignedInt2);
                    dataOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                unsignedInt2 = (unsignedInt2 - ((((unsignedInt << 4) + unsignedInt5) ^ (unsignedInt + j16)) ^ ((unsignedInt >>> 5) + unsignedInt6))) & KeyboardMap.kValueMask;
                unsignedInt = (unsignedInt - ((((unsignedInt2 << 4) + unsignedInt3) ^ (unsignedInt2 + j16)) ^ ((unsignedInt2 >>> 5) + unsignedInt4))) & KeyboardMap.kValueMask;
                j16 = (j16 - 2654435769L) & KeyboardMap.kValueMask;
                i17 = i18;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private boolean decrypt8Bytes(byte[] bArr, int i16, int i17) {
        this.pos = 0;
        while (true) {
            int i18 = this.pos;
            if (i18 >= 8) {
                byte[] bArrDecipher = decipher(this.prePlain);
                this.prePlain = bArrDecipher;
                if (bArrDecipher == null) {
                    return false;
                }
                this.contextStart += 8;
                this.crypt += 8;
                this.pos = 0;
                return true;
            }
            if (this.contextStart + i18 >= i17) {
                return true;
            }
            byte[] bArr2 = this.prePlain;
            bArr2[i18] = (byte) (bArr2[i18] ^ bArr[(this.crypt + i16) + i18]);
            this.pos = i18 + 1;
        }
    }

    private byte[] encipher(byte[] bArr) throws IOException {
        try {
            long unsignedInt = getUnsignedInt(bArr, 0, 4);
            long unsignedInt2 = getUnsignedInt(bArr, 4, 4);
            long unsignedInt3 = getUnsignedInt(this.key, 0, 4);
            long unsignedInt4 = getUnsignedInt(this.key, 4, 4);
            long unsignedInt5 = getUnsignedInt(this.key, 8, 4);
            long unsignedInt6 = getUnsignedInt(this.key, 12, 4);
            int i16 = 16;
            long j16 = 0;
            while (true) {
                int i17 = i16 - 1;
                if (i16 <= 0) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) unsignedInt);
                    dataOutputStream.writeInt((int) unsignedInt2);
                    dataOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                j16 = (j16 + 2654435769L) & KeyboardMap.kValueMask;
                unsignedInt = (unsignedInt + ((((unsignedInt2 << 4) + unsignedInt3) ^ (unsignedInt2 + j16)) ^ ((unsignedInt2 >>> 5) + unsignedInt4))) & KeyboardMap.kValueMask;
                unsignedInt2 = (unsignedInt2 + ((((unsignedInt << 4) + unsignedInt5) ^ (unsignedInt + j16)) ^ ((unsignedInt >>> 5) + unsignedInt6))) & KeyboardMap.kValueMask;
                i16 = i17;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private void encrypt8Bytes() {
        this.pos = 0;
        while (true) {
            int i16 = this.pos;
            if (i16 >= 8) {
                break;
            }
            if (this.header) {
                byte[] bArr = this.plain;
                bArr[i16] = (byte) (bArr[i16] ^ this.prePlain[i16]);
            } else {
                byte[] bArr2 = this.plain;
                bArr2[i16] = (byte) (bArr2[i16] ^ this.out[this.preCrypt + i16]);
            }
            this.pos = i16 + 1;
        }
        System.arraycopy(encipher(this.plain), 0, this.out, this.crypt, 8);
        this.pos = 0;
        while (true) {
            int i17 = this.pos;
            if (i17 >= 8) {
                System.arraycopy(this.plain, 0, this.prePlain, 0, 8);
                int i18 = this.crypt;
                this.preCrypt = i18;
                this.crypt = i18 + 8;
                this.pos = 0;
                this.header = false;
                return;
            }
            byte[] bArr3 = this.out;
            int i19 = this.crypt + i17;
            bArr3[i19] = (byte) (bArr3[i19] ^ this.prePlain[i17]);
            this.pos = i17 + 1;
        }
    }

    private static long getUnsignedInt(byte[] bArr, int i16, int i17) {
        int i18 = i17 > 8 ? i16 + 8 : i17 + i16;
        long j16 = 0;
        while (i16 < i18) {
            j16 = (j16 << 8) | (bArr[i16] & 255);
            i16++;
        }
        return (KeyboardMap.kValueMask & j16) | (j16 >>> 32);
    }

    private int rand() {
        return this.random.nextInt();
    }

    public byte[] decrypt(byte[] bArr, byte[] bArr2) {
        return decrypt(bArr, 0, bArr.length, bArr2);
    }

    public byte[] encrypt(byte[] bArr, byte[] bArr2) {
        return encrypt(bArr, 0, bArr.length, bArr2);
    }

    public byte[] decrypt(byte[] bArr, int i16, int i17, byte[] bArr2) throws IOException {
        int i18 = 0;
        this.preCrypt = 0;
        this.crypt = 0;
        this.key = bArr2;
        int i19 = i16 + 8;
        byte[] bArr3 = new byte[i19];
        if (i17 % 8 != 0 || i17 < 16) {
            return null;
        }
        byte[] bArrDecipher = decipher(bArr, i16);
        this.prePlain = bArrDecipher;
        int i26 = bArrDecipher[0] & 7;
        this.pos = i26;
        int i27 = (i17 - i26) - 10;
        if (i27 < 0) {
            return null;
        }
        for (int i28 = i16; i28 < i19; i28++) {
            bArr3[i28] = 0;
        }
        this.out = new byte[i27];
        this.preCrypt = 0;
        this.crypt = 8;
        this.contextStart = 8;
        this.pos++;
        this.padding = 1;
        while (true) {
            int i29 = this.padding;
            if (i29 > 2) {
                while (i27 != 0) {
                    int i36 = this.pos;
                    if (i36 < 8) {
                        this.out[i18] = (byte) (bArr3[(this.preCrypt + i16) + i36] ^ this.prePlain[i36]);
                        i18++;
                        i27--;
                        this.pos = i36 + 1;
                    }
                    if (this.pos == 8) {
                        this.preCrypt = this.crypt - 8;
                        if (!decrypt8Bytes(bArr, i16, i17)) {
                            return null;
                        }
                        bArr3 = bArr;
                    }
                }
                this.padding = 1;
                while (this.padding < 8) {
                    int i37 = this.pos;
                    if (i37 < 8) {
                        if ((bArr3[(this.preCrypt + i16) + i37] ^ this.prePlain[i37]) != 0) {
                            return null;
                        }
                        this.pos = i37 + 1;
                    }
                    if (this.pos == 8) {
                        this.preCrypt = this.crypt;
                        if (!decrypt8Bytes(bArr, i16, i17)) {
                            return null;
                        }
                        bArr3 = bArr;
                    }
                    this.padding++;
                }
                return this.out;
            }
            int i38 = this.pos;
            if (i38 < 8) {
                this.pos = i38 + 1;
                this.padding = i29 + 1;
            }
            if (this.pos == 8) {
                if (!decrypt8Bytes(bArr, i16, i17)) {
                    return null;
                }
                bArr3 = bArr;
            }
        }
    }

    public byte[] encrypt(byte[] bArr, int i16, int i17, byte[] bArr2) {
        int i18;
        byte[] bArr3 = new byte[8];
        this.plain = bArr3;
        this.prePlain = new byte[8];
        this.pos = 1;
        this.padding = 0;
        this.preCrypt = 0;
        this.crypt = 0;
        this.key = bArr2;
        this.header = true;
        int i19 = (i17 + 10) % 8;
        this.pos = i19;
        if (i19 != 0) {
            this.pos = 8 - i19;
        }
        this.out = new byte[this.pos + i17 + 10];
        bArr3[0] = (byte) ((rand() & 248) | this.pos);
        int i26 = 1;
        while (true) {
            i18 = this.pos;
            if (i26 > i18) {
                break;
            }
            this.plain[i26] = (byte) (rand() & 255);
            i26++;
        }
        this.pos = i18 + 1;
        for (int i27 = 0; i27 < 8; i27++) {
            this.prePlain[i27] = 0;
        }
        this.padding = 1;
        while (this.padding <= 2) {
            int i28 = this.pos;
            if (i28 < 8) {
                byte[] bArr4 = this.plain;
                this.pos = i28 + 1;
                bArr4[i28] = (byte) (rand() & 255);
                this.padding++;
            }
            if (this.pos == 8) {
                encrypt8Bytes();
            }
        }
        while (i17 > 0) {
            int i29 = this.pos;
            if (i29 < 8) {
                byte[] bArr5 = this.plain;
                this.pos = i29 + 1;
                bArr5[i29] = bArr[i16];
                i17--;
                i16++;
            }
            if (this.pos == 8) {
                encrypt8Bytes();
            }
        }
        this.padding = 1;
        while (true) {
            int i36 = this.padding;
            if (i36 > 7) {
                return this.out;
            }
            int i37 = this.pos;
            if (i37 < 8) {
                byte[] bArr6 = this.plain;
                this.pos = i37 + 1;
                bArr6[i37] = 0;
                this.padding = i36 + 1;
            }
            if (this.pos == 8) {
                encrypt8Bytes();
            }
        }
    }

    private byte[] decipher(byte[] bArr) {
        return decipher(bArr, 0);
    }
}
