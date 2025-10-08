package j12;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f276010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f276011e;

    /* renamed from: f, reason: collision with root package name */
    public int f276012f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar, Continuation continuation) {
        super(continuation);
        this.f276011e = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f276010d = obj;
        this.f276012f |= Integer.MIN_VALUE;
        Object objQ0 = this.f276011e.Q0(0, this);
        return objQ0 == uh5.a.f373049d ? objQ0 : Result.m310boximpl(objQ0);
    }
}
