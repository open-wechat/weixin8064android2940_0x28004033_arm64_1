package u75;

import android.content.Context;
import com.tencent.mm.plugin.voip.floatcard.VoipFloatCardPermissionDialog;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f371059d;

    public m6(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m6(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new m6((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f371059d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = xk5.a.f424571f;
            long jD = xk5.c.d(2, xk5.d.f424575g);
            this.f371059d = 1;
            if (kotlinx.coroutines.j1.c(jD, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        bd4.d1 d1Var = VoipFloatCardPermissionDialog.f166230f;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d1Var.a(context);
        return oh5.f0.f319900a;
    }
}
