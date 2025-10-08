package h;

import android.database.Cursor;
import di5.p;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes15.dex */
public final class g extends l implements p {
    public int L;
    public final /* synthetic */ pv.f M;
    public final /* synthetic */ int N;
    public final /* synthetic */ long P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ di5.l R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(pv.f fVar, int i16, long j16, List list, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.M = fVar;
        this.N = i16;
        this.P = j16;
        this.Q = list;
        this.R = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.M, this.N, this.P, this.Q, this.R, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.L;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = (int) this.P;
            pv.f fVar = this.M;
            Cursor cursorB = pv.f.b(fVar, 1, this.N, i17);
            while (true) {
                try {
                    boolean zMoveToNext = cursorB.moveToNext();
                    list = this.Q;
                    if (!zMoveToNext) {
                        break;
                    }
                    list.add(pv.f.a(fVar, cursorB));
                } finally {
                }
            }
            ai5.b.a(cursorB, null);
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            f fVar2 = new f(this.R, list, null);
            this.L = 1;
            if (kotlinx.coroutines.l.g(f3Var, fVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
