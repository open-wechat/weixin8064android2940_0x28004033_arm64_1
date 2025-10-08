package cy0;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f206809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(View view, Continuation continuation) {
        super(2, continuation);
        this.f206809d = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f206809d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((MMPAGView) this.f206809d).n();
        return f0.f319900a;
    }
}
