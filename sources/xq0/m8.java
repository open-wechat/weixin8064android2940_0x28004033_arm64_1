package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;

/* loaded from: classes6.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MoreTemplateFakeView f426553e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(ShootComposingPluginLayout shootComposingPluginLayout, MoreTemplateFakeView moreTemplateFakeView) {
        super(0);
        this.f426552d = shootComposingPluginLayout;
        this.f426553e = moreTemplateFakeView;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426552d;
        shootComposingPluginLayout.getRootView().removeView(this.f426553e);
        shootComposingPluginLayout.Q = null;
        return oh5.f0.f319900a;
    }
}
