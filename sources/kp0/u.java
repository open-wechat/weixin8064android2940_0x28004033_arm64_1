package kp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u extends vh5.d {

    /* renamed from: d */
    public Object f293449d;

    /* renamed from: e */
    public Object f293450e;

    /* renamed from: f */
    public /* synthetic */ Object f293451f;

    /* renamed from: g */
    public final /* synthetic */ y f293452g;

    /* renamed from: h */
    public int f293453h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar, Continuation continuation) {
        super(continuation);
        this.f293452g = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293451f = obj;
        this.f293453h |= Integer.MIN_VALUE;
        return this.f293452g.c(null, this);
    }
}
