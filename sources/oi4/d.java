package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        super(0);
        this.f320012d = mMFTSImageRecognitionUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f320012d.getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0));
    }
}
