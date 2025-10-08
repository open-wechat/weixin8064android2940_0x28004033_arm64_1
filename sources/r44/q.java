package r44;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class q extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f342015d;

    public q(Continuation continuation) {
        super(1, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new q(continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return new q((Continuation) obj).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f342015d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        u uVar = u.f342021a;
        this.f342015d = 1;
        h54.o oVar = h54.o.f259209a;
        List listW = ((k54.d) ((oh5.n) h54.o.f259213e).getValue()).w();
        int i17 = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            Iterator it = listW.iterator();
            while (it.hasNext()) {
                if (uVar.h((b64.g) it.next())) {
                    i17++;
                }
            }
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        StringBuilder sb6 = new StringBuilder("transferFriendLikeDataToAffDB: oldCount=");
        sb6.append(((LinkedList) listW).size());
        sb6.append(", successCount=");
        sb6.append(i17);
        sb6.append(", result=");
        sb6.append(Result.m318isSuccessimpl(objM311constructorimpl));
        sb6.append(", err=");
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        sb6.append(thM314exceptionOrNullimpl != null ? oh5.a.b(thM314exceptionOrNullimpl) : null);
        m2.j("MicroMsg.StatusAffDBTransfer", sb6.toString(), null);
        c0 c0Var = new c0(Result.m318isSuccessimpl(objM311constructorimpl), r1.size(), i17);
        return c0Var == aVar ? aVar : c0Var;
    }
}
