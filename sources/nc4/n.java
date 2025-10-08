package nc4;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ o f309967d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f309967d = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f309967d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        cj3.f fVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o oVar = this.f309967d;
        cj3.f fVar2 = oVar.f309973g;
        if (fVar2 != null) {
            fVar2.a();
        }
        Context context = oVar.f309972f;
        if (context != null && (fVar = oVar.f309973g) != null) {
            kotlin.jvm.internal.o.d(context);
            fVar.b(context, false, R.string.i1q, m.f309966d);
        }
        return f0.f319900a;
    }
}
