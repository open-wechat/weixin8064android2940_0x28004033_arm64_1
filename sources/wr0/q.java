package wr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public long f416763d;

    /* renamed from: e */
    public /* synthetic */ Object f416764e;

    /* renamed from: f */
    public final /* synthetic */ v f416765f;

    /* renamed from: g */
    public int f416766g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v vVar, Continuation continuation) {
        super(continuation);
        this.f416765f = vVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f416764e = obj;
        this.f416766g |= Integer.MIN_VALUE;
        return this.f416765f.b(null, null, this);
    }
}
