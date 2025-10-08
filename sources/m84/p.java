package m84;

import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.playapp.chatroom.TingChatRoomFloatBallView;
import ji1.e0;
import vt.p0;
import wt.k0;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingChatRoomFloatBallView f303579d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TingChatRoomFloatBallView tingChatRoomFloatBallView) {
        super(0);
        this.f303579d = tingChatRoomFloatBallView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        k0 k0Var = (k0) n0.c(k0.class);
        int dimensionPixelSize = this.f303579d.getResources().getDimensionPixelSize(R.dimen.dr);
        ((p0) k0Var).getClass();
        return Integer.valueOf(e0.a(dimensionPixelSize));
    }
}
