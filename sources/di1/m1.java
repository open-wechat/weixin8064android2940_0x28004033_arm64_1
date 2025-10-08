package di1;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.ball.audio_panel.view.FloatBallAudioPanelViewNew;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class m1 implements qa0.v {

    /* renamed from: a */
    public final /* synthetic */ FloatBallAudioPanelViewNew f211663a;

    public m1(FloatBallAudioPanelViewNew floatBallAudioPanelViewNew) {
        this.f211663a = floatBallAudioPanelViewNew;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        FloatBallAudioPanelViewNew floatBallAudioPanelViewNew = this.f211663a;
        if (bitmap == null || bitmap.isRecycled()) {
            int i16 = FloatBallAudioPanelViewNew.f87628h;
            floatBallAudioPanelViewNew.getClass();
            m2.e("MicroMsg.FloatBallAudioPanelView", "onLoadCoverFailed", null);
            ah0.v.V(new l1(floatBallAudioPanelViewNew));
            return;
        }
        ImageView imageView = floatBallAudioPanelViewNew.f87630e;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(0);
    }
}
