package v41;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v extends vh5.d {

    /* renamed from: d */
    public Object f378274d;

    /* renamed from: e */
    public Object f378275e;

    /* renamed from: f */
    public Object f378276f;

    /* renamed from: g */
    public /* synthetic */ Object f378277g;

    /* renamed from: h */
    public final /* synthetic */ y f378278h;

    /* renamed from: i */
    public int f378279i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, Continuation continuation) {
        super(continuation);
        this.f378278h = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f378277g = obj;
        this.f378279i |= Integer.MIN_VALUE;
        return y.C(this.f378278h, null, 0, null, null, this);
    }
}
