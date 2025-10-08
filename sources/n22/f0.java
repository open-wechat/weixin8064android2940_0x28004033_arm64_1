package n22;

import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiFeedLoader f308276d;

    /* renamed from: e */
    public final /* synthetic */ g0 f308277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(FinderPoiFeedLoader finderPoiFeedLoader, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f308276d = finderPoiFeedLoader;
        this.f308277e = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f308276d, this.f308277e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f308276d.unregisterFetchDoneListener(this.f308277e);
        return oh5.f0.f319900a;
    }
}
