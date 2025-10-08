package oi4;

import android.widget.ImageView;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320033d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320033d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = MMFTSImageRecognitionUI.G;
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320033d;
        mMFTSImageRecognitionUI.S6().end();
        ((ImageView) ((oh5.n) mMFTSImageRecognitionUI.f171626h).getValue()).setVisibility(8);
        return oh5.f0.f319900a;
    }
}
