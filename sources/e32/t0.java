package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletNativeView;

/* loaded from: classes14.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoBulletNativeView f218274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(MegaVideoBulletNativeView megaVideoBulletNativeView) {
        super(0);
        this.f218274d = megaVideoBulletNativeView;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletNativeView megaVideoBulletNativeView = this.f218274d;
        if (megaVideoBulletNativeView.getFeed().M1(megaVideoBulletNativeView.getBulletManager().f218215q)) {
            megaVideoBulletNativeView.getBulletManager().o();
            ah0.v.T(200L, new s0(megaVideoBulletNativeView));
        }
        return oh5.f0.f319900a;
    }
}
