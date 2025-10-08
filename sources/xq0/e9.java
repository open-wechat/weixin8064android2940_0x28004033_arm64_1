package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16) {
        super(0);
        this.f426338d = shootComposingPluginLayout;
        this.f426339e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f426338d.getSubtitlePlugin().setVisibility(this.f426339e ? 0 : 8);
        return oh5.f0.f319900a;
    }
}
