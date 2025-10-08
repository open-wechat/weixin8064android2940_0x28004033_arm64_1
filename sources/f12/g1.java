package f12;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f225490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f225491e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(s1 s1Var, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f225490d = s1Var;
        this.f225491e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f225490d, this.f225491e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlin.jvm.internal.h0 h0Var = this.f225491e;
        String str = (String) h0Var.f292782d;
        s1 s1Var = this.f225490d;
        String strAa = s1.aa(s1Var, str, "getIPUrl");
        if (!(strAa.length() == 0)) {
            return strAa;
        }
        String str2 = (String) s1Var.f225581g.get(h0Var.f292782d);
        if (str2 == null) {
            str2 = "";
        }
        return str2;
    }
}
