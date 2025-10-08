package r82;

import com.tencent.trtc.TRTCCloud;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mz3;

/* loaded from: classes3.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f343329e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f343330f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(long j16, o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343329e = j16;
        this.f343330f = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f343329e, this.f343330f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        TRTCCloud tRTCCloudR;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343328d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f343329e;
            this.f343328d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = this.f343330f.H;
        kotlin.jvm.internal.o.f(list, "access$getSeiInfoList$p(...)");
        o2 o2Var = this.f343330f;
        synchronized (list) {
            List list2 = o2Var.H;
            kotlin.jvm.internal.o.f(list2, "access$getSeiInfoList$p(...)");
            mz3 mz3VarT3 = o2Var.T3(list2);
            ei0.v0 v0VarD3 = o2Var.D3();
            if (v0VarD3 != null && (tRTCCloudR = v0VarD3.R()) != null) {
                tRTCCloudR.sendSEIMsg(mz3VarT3.toByteArray(), 1);
            }
            o2Var.H.clear();
            o2Var.G = false;
        }
        return oh5.f0.f319900a;
    }
}
