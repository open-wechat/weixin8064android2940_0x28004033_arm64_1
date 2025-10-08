package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletNativeView;

/* loaded from: classes14.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletNativeView f218272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(MegaVideoBulletNativeView megaVideoBulletNativeView) {
        super(0);
        this.f218272d = megaVideoBulletNativeView;
    }

    @Override // di5.a
    public Object invoke() {
        l0 bulletManager = this.f218272d.getBulletManager();
        d0 d0Var = l0.f218204t;
        bulletManager.j(0L, false);
        return oh5.f0.f319900a;
    }
}
