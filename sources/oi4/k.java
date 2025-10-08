package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320034d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = MMFTSImageRecognitionUI.M6(this.f320034d).get("imageUrl");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
