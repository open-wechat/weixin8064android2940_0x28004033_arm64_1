package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v8 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f426778d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f426779e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f426780f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426781g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(3, continuation);
        this.f426781g = shootComposingPluginLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v8 v8Var = new v8(this.f426781g, (Continuation) obj3);
        v8Var.f426779e = (String) obj;
        v8Var.f426780f = (cr0.j) obj2;
        return v8Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426778d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.f426779e;
            cr0.j jVar = (cr0.j) this.f426780f;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            u8 u8Var = new u8(str, jVar, this.f426781g, null);
            this.f426779e = null;
            this.f426778d = 1;
            if (kotlinx.coroutines.l.g(f3Var, u8Var, this) == aVar) {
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
