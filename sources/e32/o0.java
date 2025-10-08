package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletNativeView;

/* loaded from: classes14.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletNativeView f218234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f218235e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f218236f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(MegaVideoBulletNativeView megaVideoBulletNativeView, int i16, int i17) {
        super(0);
        this.f218234d = megaVideoBulletNativeView;
        this.f218235e = i16;
        this.f218236f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletNativeView megaVideoBulletNativeView = this.f218234d;
        if (megaVideoBulletNativeView.getFeed().M1(megaVideoBulletNativeView.getBulletManager().f218215q)) {
            megaVideoBulletNativeView.getBulletManager().n(this.f218235e * 1000, this.f218236f * 1000);
        }
        return oh5.f0.f319900a;
    }
}
