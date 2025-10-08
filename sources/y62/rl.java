package y62;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.k21;
import wq4.sv1;

/* loaded from: classes3.dex */
public final class rl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xl f431637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k21 f431638e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl(xl xlVar, k21 k21Var, Continuation continuation) {
        super(2, continuation);
        this.f431637d = xlVar;
        this.f431638e = k21Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rl(this.f431637d, this.f431638e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, Resources.NotFoundException {
        rl rlVar = (rl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rlVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        xl.P3(this.f431637d, (sv1) this.f431638e.getCustom(4));
        return oh5.f0.f319900a;
    }
}
