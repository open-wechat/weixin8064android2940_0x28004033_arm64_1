package j72;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f278228e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ws1 f278229f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f278230g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(v0 v0Var, ws1 ws1Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f278228e = v0Var;
        this.f278229f = ws1Var;
        this.f278230g = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f278228e, this.f278229f, this.f278230g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278227d;
        ws1 ws1Var = this.f278229f;
        v0 v0Var = this.f278228e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f278227d = 1;
            if (v0.a(v0Var, ws1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        View view = this.f278230g;
        v0Var.k(view, ws1Var);
        v0Var.j(view, ws1Var);
        return oh5.f0.f319900a;
    }
}
