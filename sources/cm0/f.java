package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f25056d;

    /* renamed from: e */
    public /* synthetic */ Object f25057e;

    /* renamed from: f */
    public final /* synthetic */ p f25058f;

    /* renamed from: g */
    public int f25059g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p pVar, Continuation continuation) {
        super(continuation);
        this.f25058f = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25057e = obj;
        this.f25059g |= Integer.MIN_VALUE;
        return this.f25058f.j(this);
    }
}
