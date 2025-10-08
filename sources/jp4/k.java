package jp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f281862d;

    /* renamed from: e */
    public Object f281863e;

    /* renamed from: f */
    public /* synthetic */ Object f281864f;

    /* renamed from: g */
    public final /* synthetic */ o f281865g;

    /* renamed from: h */
    public int f281866h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, Continuation continuation) {
        super(continuation);
        this.f281865g = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f281864f = obj;
        this.f281866h |= Integer.MIN_VALUE;
        return this.f281865g.i(null, null, this);
    }
}
