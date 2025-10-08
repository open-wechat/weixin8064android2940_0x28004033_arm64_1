package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426352d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(1);
        this.f426352d = shootComposingPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i16 = ShootComposingPluginLayout.T1;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426352d;
        kotlinx.coroutines.x0 scope = shootComposingPluginLayout.getScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new e5(shootComposingPluginLayout, zBooleanValue, null), 2, null);
        return oh5.f0.f319900a;
    }
}
