package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f261802d;

    public f1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        f1 f1Var = new f1((Continuation) obj3);
        f1Var.f261802d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        f1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("Finder.DataMerger", "catch :" + ((Throwable) this.f261802d), null);
        return oh5.f0.f319900a;
    }
}
