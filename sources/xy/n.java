package xy;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f428289d;

    /* renamed from: e */
    public Object f428290e;

    /* renamed from: f */
    public Object f428291f;

    /* renamed from: g */
    public /* synthetic */ Object f428292g;

    /* renamed from: h */
    public final /* synthetic */ q f428293h;

    /* renamed from: i */
    public int f428294i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Continuation continuation) {
        super(continuation);
        this.f428293h = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f428292g = obj;
        this.f428294i |= Integer.MIN_VALUE;
        return q.d(this.f428293h, this);
    }
}
