package gd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public long f237511d;

    /* renamed from: e */
    public Object f237512e;

    /* renamed from: f */
    public /* synthetic */ Object f237513f;

    /* renamed from: g */
    public final /* synthetic */ i f237514g;

    /* renamed from: h */
    public int f237515h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Continuation continuation) {
        super(continuation);
        this.f237514g = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f237513f = obj;
        this.f237515h |= Integer.MIN_VALUE;
        return this.f237514g.a(null, 0L, this);
    }
}
