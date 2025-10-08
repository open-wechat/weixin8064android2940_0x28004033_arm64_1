package y62;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mo extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ to f431276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(to toVar, Continuation continuation) {
        super(2, continuation);
        this.f431276d = toVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mo(this.f431276d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        mo moVar = (mo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        moVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ViewGroup viewGroup = (ViewGroup) this.f431276d.F3(R.id.szm);
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            tw4.u7.makeText(context, R.string.nj3, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
