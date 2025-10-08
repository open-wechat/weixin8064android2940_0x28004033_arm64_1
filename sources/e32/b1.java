package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletView;

/* loaded from: classes14.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoBulletView f218145d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(MegaVideoBulletView megaVideoBulletView) {
        super(0);
        this.f218145d = megaVideoBulletView;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletView megaVideoBulletView = this.f218145d;
        if (megaVideoBulletView.getFeed().M1(megaVideoBulletView.getBulletManager().f218215q)) {
            megaVideoBulletView.getBulletManager().o();
            ah0.v.T(200L, new a1(megaVideoBulletView));
        }
        return oh5.f0.f319900a;
    }
}
