package l32;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f295611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f295612e;

    /* renamed from: f, reason: collision with root package name */
    public int f295613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(i0 i0Var, Continuation continuation) {
        super(continuation);
        this.f295612e = i0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f295611d = obj;
        this.f295613f |= Integer.MIN_VALUE;
        Object objA = i0.a(this.f295612e, null, this);
        return objA == uh5.a.f373049d ? objA : Result.m310boximpl(objA);
    }
}
