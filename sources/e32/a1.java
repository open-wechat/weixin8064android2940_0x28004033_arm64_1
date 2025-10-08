package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletView;

/* loaded from: classes14.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletView f218136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(MegaVideoBulletView megaVideoBulletView) {
        super(0);
        this.f218136d = megaVideoBulletView;
    }

    @Override // di5.a
    public Object invoke() {
        l0 bulletManager = this.f218136d.getBulletManager();
        d0 d0Var = l0.f218204t;
        bulletManager.j(0L, false);
        return oh5.f0.f319900a;
    }
}
