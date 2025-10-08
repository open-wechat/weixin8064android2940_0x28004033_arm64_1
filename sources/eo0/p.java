package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f222414d;

    /* renamed from: e */
    public Object f222415e;

    /* renamed from: f */
    public Object f222416f;

    /* renamed from: g */
    public long f222417g;

    /* renamed from: h */
    public float f222418h;

    /* renamed from: i */
    public /* synthetic */ Object f222419i;

    /* renamed from: m */
    public final /* synthetic */ r f222420m;

    /* renamed from: n */
    public int f222421n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, Continuation continuation) {
        super(continuation);
        this.f222420m = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222419i = obj;
        this.f222421n |= Integer.MIN_VALUE;
        return this.f222420m.e(null, null, 0, 0L, 0.0f, this);
    }
}
