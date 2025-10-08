package j12;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f276007d;

    /* renamed from: e */
    public final /* synthetic */ t f276008e;

    /* renamed from: f */
    public int f276009f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(t tVar, Continuation continuation) {
        super(continuation);
        this.f276008e = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f276007d = obj;
        this.f276009f |= Integer.MIN_VALUE;
        Object objR2 = this.f276008e.r2(null, this);
        return objR2 == uh5.a.f373049d ? objR2 : Result.m310boximpl(objR2);
    }
}
