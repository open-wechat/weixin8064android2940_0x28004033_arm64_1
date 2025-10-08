package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320016d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = MMFTSImageRecognitionUI.M6(this.f320016d).get("skipImageUploading");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
