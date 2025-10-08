package nc4;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f309928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f309928d = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f309928d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        cj3.f fVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j jVar = this.f309928d;
        Context context = jVar.f309953f;
        if (context != null && (fVar = jVar.f309954g) != null) {
            kotlin.jvm.internal.o.d(context);
            fVar.b(context, false, R.string.i1q, c.f309927d);
        }
        return f0.f319900a;
    }
}
