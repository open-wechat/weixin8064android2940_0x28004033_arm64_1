package ft0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f233338d;

    /* renamed from: e */
    public Object f233339e;

    /* renamed from: f */
    public Object f233340f;

    /* renamed from: g */
    public /* synthetic */ Object f233341g;

    /* renamed from: h */
    public final /* synthetic */ n f233342h;

    /* renamed from: i */
    public int f233343i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, Continuation continuation) {
        super(continuation);
        this.f233342h = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f233341g = obj;
        this.f233343i |= Integer.MIN_VALUE;
        return this.f233342h.e(null, null, 0, 0.0f, this);
    }
}
