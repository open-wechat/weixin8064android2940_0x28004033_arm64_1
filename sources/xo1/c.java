package xo1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f425704d;

    /* renamed from: e */
    public /* synthetic */ Object f425705e;

    /* renamed from: f */
    public final /* synthetic */ d f425706f;

    /* renamed from: g */
    public int f425707g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f425706f = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f425705e = obj;
        this.f425707g |= Integer.MIN_VALUE;
        return this.f425706f.b(this);
    }
}
