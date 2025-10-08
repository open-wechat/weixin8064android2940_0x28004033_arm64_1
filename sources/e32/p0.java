package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletNativeView;

/* loaded from: classes14.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletNativeView f218238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f218239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(MegaVideoBulletNativeView megaVideoBulletNativeView, float f16) {
        super(0);
        this.f218238d = megaVideoBulletNativeView;
        this.f218239e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletNativeView megaVideoBulletNativeView = this.f218238d;
        if (megaVideoBulletNativeView.getFeed().M1(megaVideoBulletNativeView.getBulletManager().f218215q)) {
            megaVideoBulletNativeView.getBulletManager().b(this.f218239e, megaVideoBulletNativeView.getContext().getResources().getConfiguration().orientation == 2);
        }
        return oh5.f0.f319900a;
    }
}
