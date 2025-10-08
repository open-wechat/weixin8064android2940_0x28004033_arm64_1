package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class aa extends vh5.d {

    /* renamed from: d */
    public Object f347774d;

    /* renamed from: e */
    public Object f347775e;

    /* renamed from: f */
    public /* synthetic */ Object f347776f;

    /* renamed from: g */
    public final /* synthetic */ la f347777g;

    /* renamed from: h */
    public int f347778h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(la laVar, Continuation continuation) {
        super(continuation);
        this.f347777g = laVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347776f = obj;
        this.f347778h |= Integer.MIN_VALUE;
        return la.R3(this.f347777g, null, this);
    }
}
