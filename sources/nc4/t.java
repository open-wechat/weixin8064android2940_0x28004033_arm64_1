package nc4;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f309983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f309983d = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f309983d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z zVar = this.f309983d;
        di5.p pVar = zVar.f310006j;
        f0 f0Var = f0.f319900a;
        if (pVar == null && (context = zVar.f310002f) != null) {
            cj3.f fVar = zVar.f310003g;
            if (fVar != null) {
                kotlin.jvm.internal.o.d(context);
                fVar.b(context, false, R.string.i1q, s.f309982d);
                return f0Var;
            }
        } else if (pVar != null) {
            pVar.invoke(new Integer(0), zVar.f310007k);
            return f0Var;
        }
        return null;
    }
}
