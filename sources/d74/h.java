package d74;

import com.tencent.mm.plugin.thumbplayer.view.MMMvVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMMvVideoLayout f208594d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MMMvVideoLayout mMMvVideoLayout) {
        super(0);
        this.f208594d = mMMvVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        MMMvVideoLayout mMMvVideoLayout = this.f208594d;
        String str = mMMvVideoLayout.f164517d;
        StringBuilder sb6 = new StringBuilder("initEffector finished, currentPlayer:");
        y64.v currentPlayer = mMMvVideoLayout.getCurrentPlayer();
        sb6.append(currentPlayer != null ? currentPlayer.hashCode() : 0);
        m2.j(str, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
