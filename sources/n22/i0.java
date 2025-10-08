package n22;

import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f308287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f308288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f308289f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlin.jvm.internal.h0 h0Var, j0 j0Var, l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f308287d = h0Var;
        this.f308288e = j0Var;
        this.f308289f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f308287d, this.f308288e, this.f308289f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlin.jvm.internal.h0 h0Var = this.f308287d;
        ((FinderPoiFeedLoader) h0Var.f292782d).unregisterFetchDoneListener(this.f308288e);
        ((FinderPoiFeedLoader) h0Var.f292782d).registerFetchDoneListener(this.f308289f.f308313r);
        return oh5.f0.f319900a;
    }
}
