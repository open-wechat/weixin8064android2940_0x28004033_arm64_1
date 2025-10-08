package w72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f389562d;

    /* renamed from: e */
    public Object f389563e;

    /* renamed from: f */
    public /* synthetic */ Object f389564f;

    /* renamed from: g */
    public final /* synthetic */ q f389565g;

    /* renamed from: h */
    public int f389566h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Continuation continuation) {
        super(continuation);
        this.f389565g = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389564f = obj;
        this.f389566h |= Integer.MIN_VALUE;
        return this.f389565g.a(null, this);
    }
}
