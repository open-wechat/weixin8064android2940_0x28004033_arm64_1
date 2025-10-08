package ke2;

import com.tencent.mm.plugin.finder.live.widget.requestsong.FinderLiveRequestedSongPlayListTabView;
import java.util.ArrayList;
import java.util.List;
import od2.y7;

/* loaded from: classes9.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveRequestedSongPlayListTabView f288904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView) {
        super(0);
        this.f288904d = finderLiveRequestedSongPlayListTabView;
    }

    @Override // di5.a
    public Object invoke() {
        y7 y7Var = this.f288904d.f113049g;
        if (y7Var == null) {
            kotlin.jvm.internal.o.o("rvAdapter");
            throw null;
        }
        List list = y7Var.f318736p;
        ph5.h0.D(list);
        y7Var.notifyItemRemoved(((ArrayList) list).size());
        return oh5.f0.f319900a;
    }
}
