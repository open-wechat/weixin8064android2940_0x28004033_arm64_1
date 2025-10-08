package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class l5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ as0.f0 f426518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f426519f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(ShootComposingPluginLayout shootComposingPluginLayout, as0.f0 f0Var, di5.q qVar) {
        super(2);
        this.f426517d = shootComposingPluginLayout;
        this.f426518e = f0Var;
        this.f426519f = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        cr0.j jVar = (cr0.j) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int i16 = ShootComposingPluginLayout.T1;
        kotlinx.coroutines.x0 scope = this.f426517d.getScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new k5(this.f426518e, zBooleanValue, jVar, this.f426519f, this.f426517d, null), 2, null);
        return oh5.f0.f319900a;
    }
}
