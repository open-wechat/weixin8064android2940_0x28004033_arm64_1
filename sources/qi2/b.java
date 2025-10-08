package qi2;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f337288d;

    /* renamed from: e */
    public final /* synthetic */ l f337289e;

    /* renamed from: f */
    public int f337290f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, Continuation continuation) {
        super(continuation);
        this.f337289e = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f337288d = obj;
        this.f337290f |= Integer.MIN_VALUE;
        Object objB3 = l.B3(this.f337289e, null, this);
        return objB3 == uh5.a.f373049d ? objB3 : Result.m310boximpl(objB3);
    }
}
