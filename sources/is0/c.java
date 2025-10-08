package is0;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.av5;
import wq4.zu5;

/* loaded from: classes2.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public int f272282d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.protobuf.g f272283e;

    /* renamed from: f */
    public final /* synthetic */ String f272284f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.tencent.mm.protobuf.g gVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f272283e = gVar;
        this.f272284f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f272283e, this.f272284f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272282d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                com.tencent.mm.protobuf.g gVar = this.f272283e;
                String str = this.f272284f;
                Result.Companion companion = Result.INSTANCE;
                zu5 zu5Var = new zu5();
                zu5Var.f416397f = gVar;
                zu5Var.f416396e = str;
                zu5Var.f416395d = 1;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 11030;
                lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsbgmsearch";
                lVar.f66574a = zu5Var;
                lVar.f66575b = new av5();
                o oVarA = lVar.a();
                com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
                iVar.k(oVarA);
                this.f272282d = 1;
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
            objM311constructorimpl = Result.m311constructorimpl((av5) obj);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.CgiHelper", thM314exceptionOrNullimpl, "search music cgi error", new Object[0]);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            return null;
        }
        return objM311constructorimpl;
    }
}
