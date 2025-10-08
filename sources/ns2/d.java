package ns2;

import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;

/* loaded from: classes3.dex */
public final class d implements f0 {
    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[aisearch] startLiteApp failed", null);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.FTS.FTSVoiceAISearchViewHelper", "[aisearch] startLiteApp success", null);
    }
}
