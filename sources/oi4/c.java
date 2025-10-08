package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320004d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f320004d.getIntent().getIntExtra("entrance", 0));
    }
}
