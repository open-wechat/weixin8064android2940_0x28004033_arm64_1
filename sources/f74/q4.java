package f74;

import com.tencent.mm.plugin.ting.TingFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TingFlutterActivity f226927e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(TingFlutterActivity tingFlutterActivity, Continuation continuation) {
        super(2, continuation);
        this.f226927e = tingFlutterActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q4(this.f226927e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226926d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            TingFlutterActivity activity = this.f226927e;
            com.tencent.mm.sdk.platformtools.m2.j(activity.getC(), "exitWithAnimation from pop", null);
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.plugin.ting.uic.e0 e0Var = (com.tencent.mm.plugin.ting.uic.e0) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.ting.uic.e0.class);
            this.f226926d = 1;
            if (e0Var.d(true, true, this) == aVar) {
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
