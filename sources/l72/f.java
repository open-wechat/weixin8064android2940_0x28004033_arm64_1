package l72;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public long f296363d;

    /* renamed from: e, reason: collision with root package name */
    public Object f296364e;

    /* renamed from: f, reason: collision with root package name */
    public int f296365f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f296366g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f296366g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f296366g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f296365f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("FinderLivePkGiftAnimationScheduleController", "#inQueueReady-viewScopeLaunch wait to time out start", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            h0 h0Var = this.f296366g;
            this.f296364e = h0Var;
            this.f296363d = jCurrentTimeMillis;
            this.f296365f = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            wm4.x0 x0Var = (wm4.x0) h0Var.f292782d;
            if (x0Var != null) {
                ((g) x0Var).f296368b = new us4.n(rVar);
            }
            if (rVar.i() == aVar) {
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f296363d;
            ResultKt.throwOnFailure(obj);
        }
        m2.j("FinderLivePkGiftAnimationScheduleController", "#inQueueReady-viewScopeLaunch wait to time out end. interval=" + (System.currentTimeMillis() - j16), null);
        return f0.f319900a;
    }
}
