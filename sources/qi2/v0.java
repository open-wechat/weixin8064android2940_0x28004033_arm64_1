package qi2;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f337448d;

    /* renamed from: e */
    public final /* synthetic */ i1 f337449e;

    /* renamed from: f */
    public int f337450f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(i1 i1Var, Continuation continuation) {
        super(continuation);
        this.f337449e = i1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f337448d = obj;
        this.f337450f |= Integer.MIN_VALUE;
        Object objA = i1.a(this.f337449e, null, this);
        return objA == uh5.a.f373049d ? objA : Result.m310boximpl(objA);
    }
}
