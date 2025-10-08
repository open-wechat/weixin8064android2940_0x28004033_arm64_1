package d74;

import com.tencent.mm.plugin.thumbplayer.view.MMTPVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMTPVideoLayout f208625d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(MMTPVideoLayout mMTPVideoLayout) {
        super(0);
        this.f208625d = mMTPVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        MMTPVideoLayout mMTPVideoLayout = this.f208625d;
        String str = mMTPVideoLayout.f164548d;
        StringBuilder sb6 = new StringBuilder("init effector finished, player:");
        y64.b player = mMTPVideoLayout.getPlayer();
        sb6.append(player != null ? player.hashCode() : 0);
        m2.j(str, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
