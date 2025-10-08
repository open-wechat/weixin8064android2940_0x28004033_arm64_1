package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f426551f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(ShootComposingPluginLayout shootComposingPluginLayout, int i16, Continuation continuation) {
        super(2, continuation);
        this.f426550e = shootComposingPluginLayout;
        this.f426551f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m7(this.f426550e, this.f426551f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426549d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            l7 l7Var = new l7(this.f426550e, this.f426551f, null);
            this.f426549d = 1;
            if (kotlinx.coroutines.l.g(f3Var, l7Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
