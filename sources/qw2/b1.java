package qw2;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mm.plugin.gamelive.service.GameLiveForegroundService;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;

/* loaded from: classes6.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f340578d;

    /* renamed from: e */
    public final /* synthetic */ g1 f340579e;

    /* renamed from: f */
    public final /* synthetic */ Context f340580f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(g1 g1Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f340579e = g1Var;
        this.f340580f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f340579e, this.f340580f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        q2 q2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f340578d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g1 g1Var = this.f340579e;
            boolean z16 = false;
            if (g1Var.f340599e) {
                q2 q2Var2 = g1Var.f340600f;
                if (q2Var2 != null && q2Var2.a()) {
                    z16 = true;
                }
                if (z16 && (q2Var = g1Var.f340600f) != null) {
                    this.f340578d = 1;
                    if (u2.d(q2Var, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                try {
                    m2.j("MicroMsg.GameLiveMainProcessService", "do start service", null);
                    int i17 = Build.VERSION.SDK_INT;
                    Context context = this.f340580f;
                    if (i17 >= 26) {
                        context.startForegroundService(new Intent(context, (Class<?>) GameLiveForegroundService.class));
                    } else {
                        context.startService(new Intent(context, (Class<?>) GameLiveForegroundService.class));
                    }
                    g1Var.f340599e = true;
                } catch (Exception e16) {
                    m2.n("MicroMsg.GameLiveMainProcessService", e16, "start foreground service error", new Object[0]);
                }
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
