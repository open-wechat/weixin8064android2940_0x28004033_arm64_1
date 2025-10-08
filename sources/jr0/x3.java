package jr0;

import com.tencent.mm.modelgeo.Addr;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f283024f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(z7 z7Var, com.tencent.mm.ui.widget.dialog.r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f283023e = z7Var;
        this.f283024f = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x3(this.f283023e, this.f283024f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283022d;
        z7 z7Var = this.f283023e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            er0.k kVar = z7Var.H1;
            this.f283022d = 1;
            objC = kVar.c(this);
            if (objC == aVar) {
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
            objC = ((Result) obj).getValue();
        }
        if (Result.m317isFailureimpl(objC)) {
            objC = null;
        }
        kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new j5(z7Var, (Addr) objC, null), 3, null);
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        w3 w3Var = new w3(this.f283024f, null);
        this.f283022d = 2;
        if (kotlinx.coroutines.l.g(f3Var, w3Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
