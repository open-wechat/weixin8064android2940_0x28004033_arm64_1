package at0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.u76;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f9079d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f9080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f9080e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f9080e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f9080e;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9079d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f9079d = 1;
            obj = kotlinx.coroutines.l.g(p1.f293216c, new u(null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LinkedList linkedList = (LinkedList) obj;
        u76 u76Var = new u76();
        u76Var.f411389d = linkedList;
        try {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(u76Var.toByteArray())));
            m2.j("MicroMsg.MJTemplateApiFlutterPlugin", "getResourceList: " + linkedList.size(), null);
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new byte[0])));
            m2.e("MicroMsg.MJTemplateApiFlutterPlugin", "getResourceList", thM314exceptionOrNullimpl);
        }
        return f0Var;
    }
}
