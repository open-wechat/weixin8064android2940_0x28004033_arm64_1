package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletNativeView;

/* loaded from: classes14.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletNativeView f218219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(MegaVideoBulletNativeView megaVideoBulletNativeView) {
        super(0);
        this.f218219d = megaVideoBulletNativeView;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletNativeView megaVideoBulletNativeView = this.f218219d;
        if (megaVideoBulletNativeView.getFeed().M1(megaVideoBulletNativeView.getBulletManager().f218215q)) {
            megaVideoBulletNativeView.getBulletManager().h();
        }
        return oh5.f0.f319900a;
    }
}
