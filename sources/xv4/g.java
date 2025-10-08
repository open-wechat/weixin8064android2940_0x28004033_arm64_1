package xv4;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f427916d;

    /* renamed from: e */
    public Object f427917e;

    /* renamed from: f */
    public Object f427918f;

    /* renamed from: g */
    public Object f427919g;

    /* renamed from: h */
    public /* synthetic */ Object f427920h;

    /* renamed from: i */
    public final /* synthetic */ j f427921i;

    /* renamed from: m */
    public int f427922m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, Continuation continuation) {
        super(continuation);
        this.f427921i = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427920h = obj;
        this.f427922m |= Integer.MIN_VALUE;
        return this.f427921i.fa(null, null, false, this);
    }
}
