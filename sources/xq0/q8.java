package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class q8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426663d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426663d;
        g3 g3Var = new g3(shootComposingPluginLayout, shootComposingPluginLayout, new p8(shootComposingPluginLayout));
        g3Var.f426377n = false;
        return g3Var;
    }
}
