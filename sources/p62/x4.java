package p62;

import java.util.Iterator;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.dt1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class x4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f325216a;

    public x4(Continuation continuation) {
        this.f325216a = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zD = m82.g.d(fVar);
        Continuation continuation = this.f325216a;
        if (zD) {
            Iterator it = ((dt1) fVar.f66523d).getList(1).iterator();
            while (true) {
                if (!it.hasNext()) {
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                    break;
                }
                ns0 ns0Var = (ns0) it.next();
                if (ns0Var.getInteger(0) == 14) {
                    if (ns0Var.getInteger(1) == 0) {
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                    }
                }
            }
        } else {
            Result.Companion companion4 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        return oh5.f0.f319900a;
    }
}
