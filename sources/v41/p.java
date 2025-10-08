package v41;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f378252d;

    /* renamed from: e */
    public Object f378253e;

    /* renamed from: f */
    public Object f378254f;

    /* renamed from: g */
    public /* synthetic */ Object f378255g;

    /* renamed from: h */
    public final /* synthetic */ u f378256h;

    /* renamed from: i */
    public int f378257i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, Continuation continuation) {
        super(continuation);
        this.f378256h = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f378255g = obj;
        this.f378257i |= Integer.MIN_VALUE;
        return u.C(this.f378256h, null, this);
    }
}
