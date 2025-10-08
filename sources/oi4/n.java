package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes3.dex */
public final class n implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320041d;

    public n(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        this.f320041d = mMFTSImageRecognitionUI;
    }

    @Override // w65.d
    public void a(float f16) {
        int i16 = MMFTSImageRecognitionUI.G;
        ri4.k kVarR6 = this.f320041d.R6();
        float f17 = 1 - f16;
        float fIntValue = ((Number) ((oh5.n) kVarR6.f346407d).getValue()).intValue();
        if (f17 > 0.5f) {
            f17 = 0.5f;
        }
        kVarR6.f346412i = fIntValue * f17;
        kVarR6.I3(false);
    }

    @Override // w65.d
    public void b() {
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
    }
}
