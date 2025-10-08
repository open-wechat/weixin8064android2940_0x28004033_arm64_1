package e83;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f219756d;

    /* renamed from: e */
    public /* synthetic */ Object f219757e;

    /* renamed from: f */
    public final /* synthetic */ d f219758f;

    /* renamed from: g */
    public int f219759g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f219758f = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f219757e = obj;
        this.f219759g |= Integer.MIN_VALUE;
        return this.f219758f.b(this);
    }
}
