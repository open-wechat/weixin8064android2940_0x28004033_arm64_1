package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.List;

/* loaded from: classes6.dex */
public final /* synthetic */ class x5 extends kotlin.jvm.internal.m implements di5.r {
    public x5(Object obj) {
        super(4, obj, ShootComposingPluginLayout.class, "onSwitchToTemplate", "onSwitchToTemplate(Lkotlin/Pair;Lkotlin/Pair;ZLjava/util/List;)V", 0);
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        List p36 = (List) obj4;
        kotlin.jvm.internal.o.g(p36, "p3");
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) this.receiver;
        shootComposingPluginLayout.p0(shootComposingPluginLayout.f65472v.M);
        kotlinx.coroutines.x0 scope = shootComposingPluginLayout.getScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new x7(shootComposingPluginLayout, (oh5.l) obj, (oh5.l) obj2, p36, zBooleanValue, null), 2, null);
        return oh5.f0.f319900a;
    }
}
