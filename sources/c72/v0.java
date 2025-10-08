package c72;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.qe0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f20169e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(y0 y0Var, Continuation continuation) {
        super(2, continuation);
        this.f20169e = y0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f20169e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        LinkedList linkedList;
        ve0 ve0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20168d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y0 y0Var = this.f20169e;
            l2 l2VarY3 = y0Var.f20193a.Y3();
            qe0 qe0Var = y0Var.f20193a.f20178q;
            String str = (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? null : ve0Var.f412439n;
            l2VarY3.b("MaasInputBlankClick", !(str == null || str.length() == 0));
            b2 b2VarV3 = y0Var.f20193a.V3();
            this.f20168d = 1;
            if (b2VarV3.g("MaasInputBlankClick", this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
