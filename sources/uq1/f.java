package uq1;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f374791d;

    /* renamed from: e */
    public final /* synthetic */ j f374792e;

    /* renamed from: f */
    public int f374793f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, Continuation continuation) {
        super(continuation);
        this.f374792e = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f374791d = obj;
        this.f374793f |= Integer.MIN_VALUE;
        return this.f374792e.a(0, null, null, null, null, this);
    }
}
