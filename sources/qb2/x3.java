package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f335098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d4 f335099e;

    /* renamed from: f, reason: collision with root package name */
    public int f335100f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(d4 d4Var, Continuation continuation) {
        super(continuation);
        this.f335099e = d4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f335098d = obj;
        this.f335100f |= Integer.MIN_VALUE;
        return this.f335099e.l(null, null, null, false, this);
    }
}
