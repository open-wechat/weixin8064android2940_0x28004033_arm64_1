package vj2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public int f383441d;

    /* renamed from: e */
    public Object f383442e;

    /* renamed from: f */
    public /* synthetic */ Object f383443f;

    /* renamed from: g */
    public final /* synthetic */ u f383444g;

    /* renamed from: h */
    public int f383445h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, Continuation continuation) {
        super(continuation);
        this.f383444g = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f383443f = obj;
        this.f383445h |= Integer.MIN_VALUE;
        return this.f383444g.m(0, null, 0, this);
    }
}
