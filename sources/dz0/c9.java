package dz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c9 extends vh5.d {

    /* renamed from: d */
    public Object f217106d;

    /* renamed from: e */
    public Object f217107e;

    /* renamed from: f */
    public Object f217108f;

    /* renamed from: g */
    public boolean f217109g;

    /* renamed from: h */
    public /* synthetic */ Object f217110h;

    /* renamed from: i */
    public final /* synthetic */ h9 f217111i;

    /* renamed from: m */
    public int f217112m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(h9 h9Var, Continuation continuation) {
        super(continuation);
        this.f217111i = h9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f217110h = obj;
        this.f217112m |= Integer.MIN_VALUE;
        return h9.a(this.f217111i, null, false, this);
    }
}
