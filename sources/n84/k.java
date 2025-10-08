package n84;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ting.playapp.custom.TingCustomFlotBallView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import qa0.v;

/* loaded from: classes9.dex */
public final class k implements v {

    /* renamed from: a */
    public final /* synthetic */ TingCustomFlotBallView f309413a;

    public k(TingCustomFlotBallView tingCustomFlotBallView) {
        this.f309413a = tingCustomFlotBallView;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        TingCustomFlotBallView tingCustomFlotBallView = this.f309413a;
        if (bitmap == null || bitmap.isRecycled()) {
            int i16 = TingCustomFlotBallView.f164750i;
            tingCustomFlotBallView.getClass();
            m2.e("MicroMsg.TingRadioChannelFloatBallView", "onLoadCoverFailed", null);
            ah0.v.V(new j(tingCustomFlotBallView));
            return;
        }
        MMRoundCornerImageView mMRoundCornerImageView = tingCustomFlotBallView.f164751d;
        if (mMRoundCornerImageView == null) {
            return;
        }
        mMRoundCornerImageView.setVisibility(0);
    }
}
