package v41;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public Object f378241d;

    /* renamed from: e */
    public Object f378242e;

    /* renamed from: f */
    public Object f378243f;

    /* renamed from: g */
    public Object f378244g;

    /* renamed from: h */
    public Object f378245h;

    /* renamed from: i */
    public /* synthetic */ Object f378246i;

    /* renamed from: m */
    public final /* synthetic */ n f378247m;

    /* renamed from: n */
    public int f378248n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Continuation continuation) {
        super(continuation);
        this.f378247m = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f378246i = obj;
        this.f378248n |= Integer.MIN_VALUE;
        return n.C(this.f378247m, null, null, null, null, null, this);
    }
}
