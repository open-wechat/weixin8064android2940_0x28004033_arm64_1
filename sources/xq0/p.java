package xq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f426613d;

    /* renamed from: e */
    public final /* synthetic */ s f426614e;

    /* renamed from: f */
    public int f426615f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, Continuation continuation) {
        super(continuation);
        this.f426614e = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426613d = obj;
        this.f426615f |= Integer.MIN_VALUE;
        return this.f426614e.a(null, this);
    }
}
