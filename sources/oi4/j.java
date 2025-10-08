package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320032d;

    public j(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        this.f320032d = mMFTSImageRecognitionUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = MMFTSImageRecognitionUI.G;
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320032d;
        mMFTSImageRecognitionUI.getContentView().animate().alpha(0.0f).setDuration(200L).withEndAction(new i(mMFTSImageRecognitionUI)).start();
    }
}
