package oc4;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a0 extends vh5.d {

    /* renamed from: d */
    public Object f317863d;

    /* renamed from: e */
    public Object f317864e;

    /* renamed from: f */
    public /* synthetic */ Object f317865f;

    /* renamed from: g */
    public final /* synthetic */ b0 f317866g;

    /* renamed from: h */
    public int f317867h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, Continuation continuation) {
        super(continuation);
        this.f317866g = b0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f317865f = obj;
        this.f317867h |= Integer.MIN_VALUE;
        return this.f317866g.fa(null, this);
    }
}
