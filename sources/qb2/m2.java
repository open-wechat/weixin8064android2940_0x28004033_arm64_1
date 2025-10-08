package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f334625d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f334626e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e4 f334627f;

    /* renamed from: g, reason: collision with root package name */
    public int f334628g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(e4 e4Var, Continuation continuation) {
        super(continuation);
        this.f334627f = e4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f334626e = obj;
        this.f334628g |= Integer.MIN_VALUE;
        return this.f334627f.a0(null, null, null, null, this);
    }
}
