package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class z8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426872d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426872d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426872d;
        shootComposingPluginLayout.getAigcAgreementAlert().dismiss();
        shootComposingPluginLayout.getAigcAgreementAlert().show();
        return oh5.f0.f319900a;
    }
}
