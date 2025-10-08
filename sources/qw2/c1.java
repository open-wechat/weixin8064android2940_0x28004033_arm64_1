package qw2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.gamelive.service.GameLiveForegroundService;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f340582d;

    /* renamed from: e */
    public final /* synthetic */ Context f340583e;

    /* renamed from: f */
    public final /* synthetic */ g1 f340584f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(Context context, g1 g1Var, Continuation continuation) {
        super(2, continuation);
        this.f340583e = context;
        this.f340584f = g1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f340583e, this.f340584f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Context context = this.f340583e;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f340582d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f340582d = 1;
            if (kotlinx.coroutines.j1.b(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        try {
            m2.j("MicroMsg.GameLiveMainProcessService", "do stop service", null);
            context.stopService(new Intent(context, (Class<?>) GameLiveForegroundService.class));
            this.f340584f.f340599e = false;
        } catch (Exception e16) {
            m2.n("MicroMsg.GameLiveMainProcessService", e16, "stop foreground service error", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
