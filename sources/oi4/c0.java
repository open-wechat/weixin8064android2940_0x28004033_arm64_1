package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320005d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320005d;
        Object obj = MMFTSImageRecognitionUI.M6(mMFTSImageRecognitionUI).get("searchScene");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 0;
        return iIntValue > 0 ? Integer.valueOf(iIntValue) : Integer.valueOf(si4.b.f356657a.a(mMFTSImageRecognitionUI.Q6()));
    }
}
