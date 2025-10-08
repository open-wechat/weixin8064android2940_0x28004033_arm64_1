package kp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f293446d;

    /* renamed from: e */
    public final /* synthetic */ y f293447e;

    /* renamed from: f */
    public int f293448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar, Continuation continuation) {
        super(continuation);
        this.f293447e = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293446d = obj;
        this.f293448f |= Integer.MIN_VALUE;
        return this.f293447e.b(0, this);
    }
}
