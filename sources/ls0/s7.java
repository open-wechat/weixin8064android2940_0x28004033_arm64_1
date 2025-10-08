package ls0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class s7 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f299991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q9 f299992e;

    /* renamed from: f, reason: collision with root package name */
    public int f299993f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(q9 q9Var, Continuation continuation) {
        super(continuation);
        this.f299992e = q9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299991d = obj;
        this.f299993f |= Integer.MIN_VALUE;
        Object objQ0 = this.f299992e.q0(null, null, this);
        return objQ0 == uh5.a.f373049d ? objQ0 : Result.m310boximpl(objQ0);
    }
}
