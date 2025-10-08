package cf5;

import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public final class c extends b {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f23501a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23502b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteOrder f23503c;

    /* renamed from: d, reason: collision with root package name */
    public int f23504d;

    public c(byte[] bArr, int i16, int i17, ByteOrder byteOrder) {
        this.f23501a = bArr;
        this.f23502b = i16;
        this.f23503c = byteOrder;
    }

    public int a() {
        int i16;
        int i17;
        int i18 = this.f23504d;
        int i19 = this.f23502b + i18;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.f23501a;
        if (this.f23503c == byteOrder) {
            int i26 = i19 + 1;
            int i27 = i26 + 1;
            int i28 = ((bArr[i19] & 255) << 24) | ((bArr[i26] & 255) << 16);
            i16 = i28 | ((bArr[i27] & 255) << 8);
            i17 = (bArr[i27 + 1] & 255) << 0;
        } else {
            int i29 = i19 + 1;
            int i36 = i29 + 1;
            int i37 = ((bArr[i19] & 255) << 0) | ((bArr[i29] & 255) << 8);
            i16 = i37 | ((bArr[i36] & 255) << 16);
            i17 = (bArr[i36 + 1] & 255) << 24;
        }
        int i38 = i16 | i17;
        this.f23504d = i18 + 4;
        return i38;
    }

    public short b() {
        int i16;
        byte b16;
        int i17 = this.f23504d;
        int i18 = this.f23502b + i17;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.f23501a;
        if (this.f23503c == byteOrder) {
            i16 = bArr[i18] << 8;
            b16 = bArr[i18 + 1];
        } else {
            i16 = bArr[i18 + 1] << 8;
            b16 = bArr[i18];
        }
        short s16 = (short) ((b16 & 255) | i16);
        this.f23504d = i17 + 2;
        return s16;
    }
}
