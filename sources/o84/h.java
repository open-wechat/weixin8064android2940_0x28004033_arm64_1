package o84;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ting.playapp.finderaudio.FinderAudioFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import qa0.v;

/* loaded from: classes9.dex */
public final class h implements v {

    /* renamed from: a */
    public final /* synthetic */ FinderAudioFloatBallView f317331a;

    public h(FinderAudioFloatBallView finderAudioFloatBallView) {
        this.f317331a = finderAudioFloatBallView;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        FinderAudioFloatBallView finderAudioFloatBallView = this.f317331a;
        if (bitmap == null || bitmap.isRecycled()) {
            int i16 = FinderAudioFloatBallView.f164756i;
            finderAudioFloatBallView.getClass();
            m2.e("MicroMsg.TingRadioChannelFloatBallView", "onLoadCoverFailed", null);
            ah0.v.V(new g(finderAudioFloatBallView));
            return;
        }
        MMRoundCornerImageView mMRoundCornerImageView = finderAudioFloatBallView.f164757d;
        if (mMRoundCornerImageView == null) {
            return;
        }
        mMRoundCornerImageView.setVisibility(0);
    }
}
