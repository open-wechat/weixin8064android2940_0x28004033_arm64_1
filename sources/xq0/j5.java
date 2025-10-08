package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ as0.f0 f426452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(ShootComposingPluginLayout shootComposingPluginLayout, as0.f0 f0Var) {
        super(1);
        this.f426451d = shootComposingPluginLayout;
        this.f426452e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = ShootComposingPluginLayout.T1;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426451d;
        kotlinx.coroutines.x0 scope = shootComposingPluginLayout.getScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new i5(this.f426452e, shootComposingPluginLayout, iIntValue, null), 2, null);
        return oh5.f0.f319900a;
    }
}
