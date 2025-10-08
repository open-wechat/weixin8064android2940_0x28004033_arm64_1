package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes13.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f335253d;

    /* renamed from: e */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335254e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f335254e = multiVideoFullScreenPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f335254e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335253d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335254e;
            multiVideoFullScreenPluginLayout.H.b();
            com.tencent.mm.plugin.vlog.model.v0.d();
            k kVar = multiVideoFullScreenPluginLayout.f165789w;
            if (kVar == null) {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
            kVar.F();
            multiVideoFullScreenPluginLayout.f165778q1.getClass();
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            b0 b0Var = new b0(multiVideoFullScreenPluginLayout, null);
            this.f335253d = 1;
            if (kotlinx.coroutines.l.g(f3Var, b0Var, this) == aVar) {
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
