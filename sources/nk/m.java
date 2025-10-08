package nk;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class m implements l {

    /* renamed from: a, reason: collision with root package name */
    public int f312451a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f312452b = 0;

    /* renamed from: c, reason: collision with root package name */
    public short[] f312453c;

    @Override // nk.l
    public byte[] a(byte[] bArr) {
        int length = a.a(bArr, bArr.length).length - 1;
        int length2 = (int) (r9.length * (this.f312452b / this.f312451a));
        short[] sArr = this.f312453c;
        if (sArr == null || sArr.length != length2) {
            this.f312453c = new short[length2];
        }
        Arrays.fill(this.f312453c, 0, length2, (short) 0);
        for (int i16 = 0; i16 < length2; i16++) {
            float f16 = (i16 * this.f312451a) / this.f312452b;
            int i17 = (int) f16;
            float f17 = f16 - i17;
            this.f312453c[i16] = (short) (((1.0f - f17) * r9[i17]) + (f17 * r9[i17 == length ? length : i17 + 1]));
        }
        return a.d(this.f312453c);
    }

    @Override // nk.l
    public boolean b(String str, int i16, int i17, int i18, int i19) {
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i18)};
        int i26 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.LinearResampleAlgorithm", "linear resample algorithm  sSample:%d, dSample:%d", objArr);
        this.f312451a = i16;
        this.f312452b = i18;
        return true;
    }

    @Override // nk.l
    public boolean release() {
        return false;
    }
}
