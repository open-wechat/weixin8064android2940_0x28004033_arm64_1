package cy0;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f206804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View view, Continuation continuation) {
        super(2, continuation);
        this.f206804d = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f206804d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((PAGView) this.f206804d).stop();
        return f0.f319900a;
    }
}
