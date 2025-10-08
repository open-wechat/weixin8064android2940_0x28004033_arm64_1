package e32;

import com.tencent.mm.plugin.finder.bullet.MegaVideoBulletView;

/* loaded from: classes14.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MegaVideoBulletView f218286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f218287e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f218288f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(MegaVideoBulletView megaVideoBulletView, int i16, int i17) {
        super(0);
        this.f218286d = megaVideoBulletView;
        this.f218287e = i16;
        this.f218288f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoBulletView megaVideoBulletView = this.f218286d;
        if (megaVideoBulletView.getFeed().M1(megaVideoBulletView.getBulletManager().f218215q)) {
            megaVideoBulletView.getBulletManager().n(this.f218287e * 1000, this.f218288f * 1000);
        }
        return oh5.f0.f319900a;
    }
}
