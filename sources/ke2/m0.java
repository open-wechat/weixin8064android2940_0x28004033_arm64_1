package ke2;

import com.tencent.mm.plugin.finder.live.widget.requestsong.FinderLiveRequestedSongPlayListTabView;
import od2.f9;
import od2.y7;

/* loaded from: classes9.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveRequestedSongPlayListTabView f288887d;

    /* renamed from: e */
    public final /* synthetic */ int f288888e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView, int i16) {
        super(0);
        this.f288887d = finderLiveRequestedSongPlayListTabView;
        this.f288888e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        y7 y7Var = this.f288887d.f113049g;
        if (y7Var != null) {
            y7Var.C(2, f9.f318165q, this.f288888e, 1, null);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("rvAdapter");
        throw null;
    }
}
