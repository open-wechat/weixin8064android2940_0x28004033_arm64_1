package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320030d;

    public i(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        this.f320030d = mMFTSImageRecognitionUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = MMFTSImageRecognitionUI.G;
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320030d;
        if (!mMFTSImageRecognitionUI.F) {
            mMFTSImageRecognitionUI.F = true;
            di5.p pVar = (di5.p) ((oh5.n) mMFTSImageRecognitionUI.C).getValue();
            if (pVar != null) {
                pVar.invoke("enter", null);
            }
        }
        di5.p pVar2 = (di5.p) ((oh5.n) mMFTSImageRecognitionUI.C).getValue();
        if (pVar2 != null) {
            pVar2.invoke("dismiss", null);
        }
        super/*com.tencent.mm.ui.MMActivity*/.finish();
    }
}
