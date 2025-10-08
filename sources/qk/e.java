package qk;

import java.lang.reflect.Array;

/* loaded from: classes13.dex */
public abstract class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public short[][] f337737a = (short[][]) Array.newInstance((Class<?>) Short.TYPE, 1, 1);

    /* renamed from: b, reason: collision with root package name */
    public int f337738b = 1;

    /* renamed from: c, reason: collision with root package name */
    public int f337739c = 1;

    /* renamed from: d, reason: collision with root package name */
    public short[] f337740d = new short[1];

    /* renamed from: e, reason: collision with root package name */
    public int f337741e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final int f337742f = 32767;

    /* renamed from: g, reason: collision with root package name */
    public final int f337743g = -32768;

    /* renamed from: h, reason: collision with root package name */
    public kk.b f337744h;

    public byte[] a(int i16, int i17) {
        kk.b bVar = this.f337744h;
        byte[] bArr = bVar != null ? bVar.f290803c : null;
        if (bArr == null || bArr.length != i16) {
            bArr = new byte[i16];
        }
        for (int i18 = 0; i18 < i17; i18++) {
            int i19 = i18 * 2;
            short s16 = this.f337740d[i18];
            bArr[i19] = (byte) (s16 & 255);
            bArr[i19 + 1] = (byte) ((s16 & 65280) >> 8);
        }
        return bArr;
    }

    public abstract byte[] b(int i16, int i17, int i18);

    public short c(int i16) {
        int i17 = this.f337742f;
        if (i16 > i17) {
            return (short) i17;
        }
        int i18 = this.f337743g;
        return i16 < i18 ? (short) i18 : (short) i16;
    }
}
