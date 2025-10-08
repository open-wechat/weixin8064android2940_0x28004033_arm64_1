package nk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class i extends e {
    public i(String str, int i16, int i17, int i18, int i19, int i26, int i27) {
        this(str, i16, i17, i18, i19, i26, i27, 1);
    }

    public i(String str, int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        super(i28);
        Object[] objArr = {str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27)};
        int i29 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioVariableConvertProcess", "AudioVariableConvertProcess src:%s, srcSampleRate:%d, srcChannels:%d, srcBitDepth:%d, desSampleRate:%d, desChannels:%d, desBitDepth:%d", objArr);
        this.f312435l = uk.a.a(str);
        d.a();
        if (i19 > 0) {
            this.f312429f = i19;
        }
        if (i26 > 0) {
            this.f312430g = i26;
        }
        if (i19 > 0) {
            this.f312431h = i27;
        }
        g(i16, i17, i18);
    }
}
