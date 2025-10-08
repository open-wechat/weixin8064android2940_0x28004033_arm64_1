package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletNativeView;

/* loaded from: classes14.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletNativeView f218232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(MegaVideoBulletNativeView megaVideoBulletNativeView) {
        super(0);
        this.f218232d = megaVideoBulletNativeView;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletNativeView megaVideoBulletNativeView = this.f218232d;
        if (megaVideoBulletNativeView.getFeed().M1(megaVideoBulletNativeView.getBulletManager().f218215q)) {
            megaVideoBulletNativeView.getBulletManager().k();
        }
        return oh5.f0.f319900a;
    }
}
