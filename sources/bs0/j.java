package bs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f17623d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f17624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f17625f;

    /* renamed from: g, reason: collision with root package name */
    public int f17626g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f17625f = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f17624e = obj;
        this.f17626g |= Integer.MIN_VALUE;
        return this.f17625f.y3(this);
    }
}
