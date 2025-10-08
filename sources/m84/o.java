package m84;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ting.playapp.chatroom.TingChatRoomFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes9.dex */
public final class o implements qa0.v {

    /* renamed from: a */
    public final /* synthetic */ TingChatRoomFloatBallView f303578a;

    public o(TingChatRoomFloatBallView tingChatRoomFloatBallView) {
        this.f303578a = tingChatRoomFloatBallView;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        TingChatRoomFloatBallView tingChatRoomFloatBallView = this.f303578a;
        if (bitmap == null || bitmap.isRecycled()) {
            int i16 = TingChatRoomFloatBallView.f164744i;
            tingChatRoomFloatBallView.getClass();
            m2.e("MicroMsg.TingChatRoomFloatBallView", "onLoadCoverFailed", null);
            ah0.v.V(new n(tingChatRoomFloatBallView));
            return;
        }
        MMRoundCornerImageView mMRoundCornerImageView = tingChatRoomFloatBallView.f164745d;
        if (mMRoundCornerImageView == null) {
            return;
        }
        mMRoundCornerImageView.setVisibility(0);
    }
}
