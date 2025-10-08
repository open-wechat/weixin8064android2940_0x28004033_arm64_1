package sz2;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f359835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f359836e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(kotlin.jvm.internal.h0 h0Var, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f359835d = h0Var;
        this.f359836e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f359835d, this.f359836e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m mVar = this.f359836e;
        this.f359835d.f292782d = tw4.e1.P(mVar.getActivity(), mVar.getString(R.string.f46545yv), mVar.getString(R.string.g9k), true, true, null);
        return oh5.f0.f319900a;
    }
}
