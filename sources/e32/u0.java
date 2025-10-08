package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletView;

/* loaded from: classes14.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletView f218275d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(MegaVideoBulletView megaVideoBulletView) {
        super(0);
        this.f218275d = megaVideoBulletView;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletView megaVideoBulletView = this.f218275d;
        if (megaVideoBulletView.getFeed().M1(megaVideoBulletView.getBulletManager().f218215q)) {
            megaVideoBulletView.getBulletManager().h();
        }
        return oh5.f0.f319900a;
    }
}
