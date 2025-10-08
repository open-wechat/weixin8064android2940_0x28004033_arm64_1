package q84;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ting.playapp.radio_channel.floatball.TingRadioChannelFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import qa0.v;

/* loaded from: classes9.dex */
public final class h implements v {

    /* renamed from: a */
    public final /* synthetic */ TingRadioChannelFloatBallView f333699a;

    public h(TingRadioChannelFloatBallView tingRadioChannelFloatBallView) {
        this.f333699a = tingRadioChannelFloatBallView;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        TingRadioChannelFloatBallView tingRadioChannelFloatBallView = this.f333699a;
        if (bitmap == null || bitmap.isRecycled()) {
            int i16 = TingRadioChannelFloatBallView.f164762i;
            tingRadioChannelFloatBallView.getClass();
            m2.e("MicroMsg.TingRadioChannelFloatBallView", "onLoadCoverFailed", null);
            ah0.v.V(new g(tingRadioChannelFloatBallView));
            return;
        }
        MMRoundCornerImageView mMRoundCornerImageView = tingRadioChannelFloatBallView.f164763d;
        if (mMRoundCornerImageView == null) {
            return;
        }
        mMRoundCornerImageView.setVisibility(0);
    }
}
