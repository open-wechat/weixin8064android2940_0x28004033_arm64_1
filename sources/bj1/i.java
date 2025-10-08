package bj1;

import aj1.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class i extends a {

    /* renamed from: m, reason: collision with root package name */
    public static final String f16454m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f16455n;

    /* renamed from: g, reason: collision with root package name */
    public int f16456g;

    /* renamed from: h, reason: collision with root package name */
    public int f16457h;

    /* renamed from: i, reason: collision with root package name */
    public int f16458i;

    static {
        int i16 = n0.f3946a;
        f16454m = "0000fea1-0000-1000-8000-00805f9b34fb";
        f16455n = "0000fea2-0000-1000-8000-00805f9b34fb";
    }

    public i() {
        this.f16426e = null;
        this.f16427f = 8;
        this.f16425d = 1L;
        this.f16456g = -1;
        this.f16457h = -1;
        this.f16458i = -1;
    }

    @Override // bj1.a
    public byte[] a() {
        if (this.f16456g < 0) {
            m2.e("bj1.i", "stepCount is invalid", null);
            return null;
        }
        int i16 = this.f16457h >= 0 ? 7 : 4;
        if (this.f16458i >= 0) {
            i16 += 3;
        }
        byte[] bArr = new byte[i16];
        bArr[0] = 1;
        int i17 = 1;
        for (int i18 = 0; i18 < 3; i18++) {
            bArr[i17] = (byte) ((this.f16456g >> (i18 * 8)) & 255);
            i17++;
        }
        if (this.f16457h >= 0) {
            bArr[0] = (byte) (bArr[0] | 2);
            for (int i19 = 0; i19 < 3; i19++) {
                bArr[i17] = (byte) ((this.f16457h >> (i19 * 8)) & 255);
                i17++;
            }
        }
        if (this.f16458i >= 0) {
            bArr[0] = 4;
            for (int i26 = 0; i26 < 3; i26++) {
                bArr[i17] = (byte) ((this.f16458i >> (i26 * 8)) & 255);
                i17++;
            }
        }
        return bArr;
    }
}
