package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class o6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426605d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426605d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426605d;
        return new hr0.z0(shootComposingPluginLayout.getSideToolbar(), shootComposingPluginLayout.getRootView());
    }
}
