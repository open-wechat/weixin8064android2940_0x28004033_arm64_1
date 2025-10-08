package xq1;

import com.tencent.mm.modelbase.n1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f426934e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f426935f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f426936g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b0 b0Var, n1 n1Var, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f426934e = b0Var;
        this.f426935f = n1Var;
        this.f426936g = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f426934e, this.f426935f, this.f426936g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426933d;
        b0 b0Var = this.f426934e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f426933d = 1;
            if (b0.a(b0Var, this.f426935f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        i iVar = this.f426936g;
        int i17 = iVar.f426914a;
        m mVar = b0Var.f426895l;
        this.f426933d = 2;
        if (mVar.a(iVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
