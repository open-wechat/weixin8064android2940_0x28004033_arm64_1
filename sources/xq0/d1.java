package xq0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f426292f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426291e = e1Var;
        this.f426292f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f426291e, this.f426292f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426290d;
        boolean z16 = this.f426292f;
        e1 e1Var = this.f426291e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f426290d = 1;
            e1Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            e1Var.f426316a.z0(z16, new b1(nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        MJRecordingFinishInfo mJRecordingFinishInfo = (MJRecordingFinishInfo) obj;
        d0 d0Var = (mJRecordingFinishInfo == null || !z16) ? d0.f426280f : d0.f426278d;
        e1Var.f(d0Var);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        c1 c1Var = new c1(mJRecordingFinishInfo, e1Var, null);
        this.f426290d = 2;
        if (kotlinx.coroutines.l.g(f3Var, c1Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
