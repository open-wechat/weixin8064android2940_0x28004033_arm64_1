package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletNativeView;

/* loaded from: classes14.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletNativeView f218254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f218255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(MegaVideoBulletNativeView megaVideoBulletNativeView, int i16) {
        super(0);
        this.f218254d = megaVideoBulletNativeView;
        this.f218255e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletNativeView megaVideoBulletNativeView = this.f218254d;
        if (megaVideoBulletNativeView.getFeed().M1(megaVideoBulletNativeView.getBulletManager().f218215q)) {
            megaVideoBulletNativeView.getBulletManager().l(this.f218255e);
        }
        return oh5.f0.f319900a;
    }
}
