package th1;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f364481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f364482e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(v vVar, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f364481d = vVar;
        this.f364482e = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f364481d, this.f364482e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f364481d;
        d2 d2Var = new d2(vVar.getString(R.string.f48670n03), null, vVar.getString(R.string.aby), new i(vVar));
        ft4.f fVarJ3 = vVar.J3();
        if (fVarJ3 != null) {
            fVarJ3.v(d2Var);
        }
        this.f364482e.dismiss();
        return oh5.f0.f319900a;
    }
}
