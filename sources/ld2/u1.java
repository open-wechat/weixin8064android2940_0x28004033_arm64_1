package ld2;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u1 extends vh5.l implements di5.p {
    public u1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new u1((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            String str = w1.f297837a;
            r6 r6Var = new r6(str);
            StringBuilder sb6 = new StringBuilder("deleteSongDecodeResource fileDir: ");
            sb6.append(r6Var);
            sb6.append(" size: ");
            r6[] r6VarArrE = r6Var.E();
            sb6.append(r6VarArrE != null ? new Integer(r6VarArrE.length) : null);
            com.tencent.mm.sdk.platformtools.m2.j("LiveKTVResourceUtil", sb6.toString(), null);
            return Boolean.valueOf(w6.g(str, true));
        } catch (Throwable unused) {
            StringBuilder sb7 = new StringBuilder("deleteSongDecodeResource error, ");
            oh5.f0 f0Var = oh5.f0.f319900a;
            sb7.append(f0Var);
            com.tencent.mm.sdk.platformtools.m2.e("LiveKTVResourceUtil", sb7.toString(), null);
            return f0Var;
        }
    }
}
