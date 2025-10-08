package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final /* synthetic */ class u5 extends kotlin.jvm.internal.m implements di5.p {
    public u5(Object obj) {
        super(2, obj, ShootComposingPluginLayout.class, "onCoreStateChanged", "onCoreStateChanged(Lcom/tencent/mm/mj_publisher/finder/shoot_composing/viewmodel/CorePlugin$State;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/viewmodel/CorePlugin$State;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jr0.v p06 = (jr0.v) obj;
        jr0.v p16 = (jr0.v) obj2;
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) this.receiver;
        int i16 = ShootComposingPluginLayout.T1;
        kotlinx.coroutines.x0 scope = shootComposingPluginLayout.getScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new j7(shootComposingPluginLayout, p16, p06, null), 2, null);
        return oh5.f0.f319900a;
    }
}
