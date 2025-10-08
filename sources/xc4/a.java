package xc4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.n56;
import wq4.o56;

/* loaded from: classes.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f422379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f422380e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, Continuation continuation) {
        super(2, continuation);
        this.f422380e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f422380e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f422379d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                int i17 = this.f422380e;
                Result.Companion companion = Result.INSTANCE;
                n56 n56Var = new n56();
                n56Var.f405407d = i17;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 615;
                lVar.f66576c = "/cgi-bin/micromsg-bin/switchopvoiceprint";
                lVar.f66574a = n56Var;
                lVar.f66575b = new o56();
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
                iVar.k(oVarA);
                this.f422379d = 1;
                obj = ch0.h.a(iVar, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM311constructorimpl = Result.m311constructorimpl((o56) obj);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.CgiHelper", thM314exceptionOrNullimpl, "switchOpError", new Object[0]);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            return null;
        }
        return objM311constructorimpl;
    }
}
