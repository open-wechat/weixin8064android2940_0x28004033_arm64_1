package ls0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class u9 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f300057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb f300058e;

    /* renamed from: f, reason: collision with root package name */
    public int f300059f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(vb vbVar, Continuation continuation) {
        super(continuation);
        this.f300058e = vbVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f300057d = obj;
        this.f300059f |= Integer.MIN_VALUE;
        Object objQ0 = this.f300058e.q0(null, null, this);
        return objQ0 == uh5.a.f373049d ? objQ0 : Result.m310boximpl(objQ0);
    }
}
