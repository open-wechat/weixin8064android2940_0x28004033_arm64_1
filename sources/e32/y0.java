package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletView;

/* loaded from: classes14.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletView f218297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f218298e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(MegaVideoBulletView megaVideoBulletView, int i16) {
        super(0);
        this.f218297d = megaVideoBulletView;
        this.f218298e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletView megaVideoBulletView = this.f218297d;
        if (megaVideoBulletView.getFeed().M1(megaVideoBulletView.getBulletManager().f218215q)) {
            megaVideoBulletView.getBulletManager().l(this.f218298e);
        }
        return oh5.f0.f319900a;
    }
}
