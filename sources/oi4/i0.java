package oi4;

import android.widget.ImageView;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320031d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = MMFTSImageRecognitionUI.G;
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320031d;
        ((ImageView) ((oh5.n) mMFTSImageRecognitionUI.f171626h).getValue()).setVisibility(0);
        mMFTSImageRecognitionUI.S6().start();
        return oh5.f0.f319900a;
    }
}
