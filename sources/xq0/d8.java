package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;

/* loaded from: classes6.dex */
public final class d8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MoreTemplateFakeView f426303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426304e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(MoreTemplateFakeView moreTemplateFakeView, ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426303d = moreTemplateFakeView;
        this.f426304e = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        this.f426303d.setEnabled(true);
        this.f426304e.L1 = false;
        return oh5.f0.f319900a;
    }
}
