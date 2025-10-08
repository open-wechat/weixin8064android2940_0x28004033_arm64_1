package cv;

import com.tencent.mm.storage.s8;
import com.tencent.mm.storage.t8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f206242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f206243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f206244f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q qVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f206243e = qVar;
        this.f206244f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f206243e, this.f206244f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f206242d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s8 s8Var = t8.f183803a;
            this.f206242d = 1;
            obj = s8Var.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.p(new i(this.f206243e, this.f206244f, (com.tencent.wechat.mm.biz.b1) obj));
        return oh5.f0.f319900a;
    }
}
