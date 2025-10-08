package v53;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f378839d;

    /* renamed from: e */
    public Object f378840e;

    /* renamed from: f */
    public Object f378841f;

    /* renamed from: g */
    public Object f378842g;

    /* renamed from: h */
    public long f378843h;

    /* renamed from: i */
    public /* synthetic */ Object f378844i;

    /* renamed from: m */
    public final /* synthetic */ p f378845m;

    /* renamed from: n */
    public int f378846n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Continuation continuation) {
        super(continuation);
        this.f378845m = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f378844i = obj;
        this.f378846n |= Integer.MIN_VALUE;
        return p.b(this.f378845m, null, null, null, null, this);
    }
}
