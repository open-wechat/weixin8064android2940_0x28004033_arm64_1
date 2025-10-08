package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426419d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426419d;
        return new hr0.f(shootComposingPluginLayout.getSideToolbar(), shootComposingPluginLayout.getRootView(), shootComposingPluginLayout.f65472v);
    }
}
