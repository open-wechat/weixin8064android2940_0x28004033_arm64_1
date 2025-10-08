package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes13.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f335260d;

    /* renamed from: e */
    public final /* synthetic */ MultiVideoPluginLayout f335261e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(MultiVideoPluginLayout multiVideoPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f335261e = multiVideoPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f335261e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335260d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MultiVideoPluginLayout multiVideoPluginLayout = this.f335261e;
            multiVideoPluginLayout.G.b();
            com.tencent.mm.plugin.vlog.model.v0.d();
            multiVideoPluginLayout.f165819v.F();
            multiVideoPluginLayout.f165808p1.getClass();
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            c1 c1Var = new c1(multiVideoPluginLayout, null);
            this.f335260d = 1;
            if (kotlinx.coroutines.l.g(f3Var, c1Var, this) == aVar) {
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
