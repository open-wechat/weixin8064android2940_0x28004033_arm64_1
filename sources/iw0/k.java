package iw0;

import com.tencent.mm.modelvoiceaddr.ui.VoiceSearchLayout;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class k implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceSearchLayout f273171d;

    public k(VoiceSearchLayout voiceSearchLayout) {
        this.f273171d = voiceSearchLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        VoiceSearchLayout voiceSearchLayout = this.f273171d;
        gw0.p pVar = voiceSearchLayout.f67644n;
        if (pVar == null) {
            return true;
        }
        int i16 = voiceSearchLayout.f67648r;
        int[] iArr = VoiceSearchLayout.f67636v;
        if (i16 < 5) {
            voiceSearchLayout.f67648r = i16 + 1;
            voiceSearchLayout.setAmpImage(iArr[i16]);
            return true;
        }
        int i17 = pVar.f256564e;
        pVar.f256564e = 0;
        if (i17 > gw0.p.f256562v) {
            gw0.p.f256562v = i17;
        }
        int i18 = (i17 * 100) / gw0.p.f256562v;
        int i19 = voiceSearchLayout.f67645o;
        int i26 = voiceSearchLayout.f67646p;
        if (i19 == i26) {
            if (i18 <= 10) {
                int i27 = voiceSearchLayout.f67647q + 1;
                voiceSearchLayout.f67647q = i27;
                int[] iArr2 = VoiceSearchLayout.f67635u;
                if (i27 >= 10) {
                    voiceSearchLayout.f67647q = 0;
                }
                voiceSearchLayout.setAmpImage(iArr2[voiceSearchLayout.f67647q]);
                return true;
            }
            int i28 = i18 / 5;
            int[] iArr3 = VoiceSearchLayout.f67634t;
            if (i28 >= 14) {
                i28 = 13;
            }
            voiceSearchLayout.f67646p = i28;
        } else if (i19 > i26) {
            voiceSearchLayout.f67645o = i19 - 1;
        } else {
            voiceSearchLayout.f67645o = i19 + 1;
        }
        voiceSearchLayout.setAmpImage(VoiceSearchLayout.f67634t[i19]);
        return true;
    }
}
