package nk;

import com.tencent.mm.audio.mix.jni.SilkResampleJni;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class n implements l {

    /* renamed from: a, reason: collision with root package name */
    public int f312454a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f312455b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f312456c;

    @Override // nk.l
    public byte[] a(byte[] bArr) {
        short[] sArrA = a.a(bArr, bArr.length);
        int length = sArrA.length;
        int i16 = this.f312455b;
        int i17 = this.f312454a;
        int i18 = (length * i16) / i17;
        if (i16 % i17 != 0) {
            i18++;
        }
        short[] sArr = new short[i18];
        if (SilkResampleJni.resamplePcm(this.f312456c, i17, i16, sArrA, sArrA.length, sArr) != -1) {
            return a.d(sArr);
        }
        Object[] objArr = {this.f312456c};
        int i19 = uk.b.f373543a;
        m2.e("MicroMsg.Mix.SilkResampleAlgorithm", "resamplePcm result is -1, fileName:%s", objArr);
        return null;
    }

    @Override // nk.l
    public boolean b(String str, int i16, int i17, int i18, int i19) {
        this.f312454a = i16;
        this.f312455b = i18;
        this.f312456c = str;
        Object[] objArr = {str, Integer.valueOf(i16), Integer.valueOf(i18)};
        int i26 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.SilkResampleAlgorithm", "initResample, fileName:%s, sSample:%d, dSample:%d", objArr);
        if (SilkResampleJni.initResample(str, i16, i18) != -1) {
            return true;
        }
        m2.e("MicroMsg.Mix.SilkResampleAlgorithm", "initResample result is -1, fileName:%s", str);
        return false;
    }

    @Override // nk.l
    public boolean release() {
        if (SilkResampleJni.clearResample(this.f312456c) == -1) {
            int i16 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.SilkResampleAlgorithm", "clearResample result is -1", null);
            return false;
        }
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.SilkResampleAlgorithm", "release", null);
        return true;
    }
}
