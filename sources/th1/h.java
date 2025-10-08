package th1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f364470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f364471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f364472f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r3 r3Var, v vVar, ih1.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f364470d = r3Var;
        this.f364471e = vVar;
        this.f364472f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f364470d, this.f364471e, this.f364472f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f364470d.dismiss();
        yg1.q qVar = yg1.q.f436621a;
        v vVar = this.f364471e;
        AppCompatActivity activity = vVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        qVar.b((MMActivity) activity, this.f364472f, new g(vVar));
        return oh5.f0.f319900a;
    }
}
