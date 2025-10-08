package wr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f416775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f416776e;

    /* renamed from: f, reason: collision with root package name */
    public int f416777f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, Continuation continuation) {
        super(continuation);
        this.f416776e = vVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f416775d = obj;
        this.f416777f |= Integer.MIN_VALUE;
        return this.f416776e.f(null, null, this);
    }
}
