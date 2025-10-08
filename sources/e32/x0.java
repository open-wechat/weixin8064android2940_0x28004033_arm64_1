package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletView;

/* loaded from: classes14.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletView f218294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f218295e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(MegaVideoBulletView megaVideoBulletView, float f16) {
        super(0);
        this.f218294d = megaVideoBulletView;
        this.f218295e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletView megaVideoBulletView = this.f218294d;
        if (megaVideoBulletView.getFeed().M1(megaVideoBulletView.getBulletManager().f218215q)) {
            megaVideoBulletView.getBulletManager().b(this.f218295e, megaVideoBulletView.getContext().getResources().getConfiguration().orientation == 2);
        }
        return oh5.f0.f319900a;
    }
}
