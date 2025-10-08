package us4;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f375418d;

    /* renamed from: e */
    public long f375419e;

    /* renamed from: f */
    public /* synthetic */ Object f375420f;

    /* renamed from: g */
    public final /* synthetic */ h f375421g;

    /* renamed from: h */
    public int f375422h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f375421g = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f375420f = obj;
        this.f375422h |= Integer.MIN_VALUE;
        return this.f375421g.e(0L, this);
    }
}
