package di1;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.ball.audio_panel.view.AudioPanelTaskBarViewRecommendV2;

/* loaded from: classes9.dex */
public final class k0 implements qa0.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioPanelTaskBarViewRecommendV2 f211655a;

    public k0(AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2) {
        this.f211655a = audioPanelTaskBarViewRecommendV2;
    }

    @Override // qa0.v
    public void a(String imageKey, View view, Bitmap bitmap, boolean z16) {
        int i16 = AudioPanelTaskBarViewRecommendV2.B;
        AudioPanelTaskBarViewRecommendV2 audioPanelTaskBarViewRecommendV2 = this.f211655a;
        audioPanelTaskBarViewRecommendV2.getClass();
        if ((imageKey == null || imageKey.length() == 0) || !z16) {
            audioPanelTaskBarViewRecommendV2.q();
            return;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            audioPanelTaskBarViewRecommendV2.q();
            return;
        }
        qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
        RelativeLayout relativeLayout = audioPanelTaskBarViewRecommendV2.f87591p;
        if (relativeLayout == null) {
            kotlin.jvm.internal.o.o("recommendContainer");
            throw null;
        }
        e0 e0Var = new e0(audioPanelTaskBarViewRecommendV2);
        s74.m0 m0Var = (s74.m0) tVar;
        m0Var.getClass();
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        m0Var.Pa(imageKey, relativeLayout, bitmap, null, e0Var);
    }
}
