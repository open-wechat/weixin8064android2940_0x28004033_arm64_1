package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class s8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426714d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426714d;
        return new hr0.b1(shootComposingPluginLayout.getSideToolbar(), shootComposingPluginLayout.f65472v);
    }
}
