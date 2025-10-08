package qx;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class v extends vh5.d {

    /* renamed from: d */
    public Object f340824d;

    /* renamed from: e */
    public Object f340825e;

    /* renamed from: f */
    public Object f340826f;

    /* renamed from: g */
    public Object f340827g;

    /* renamed from: h */
    public Object f340828h;

    /* renamed from: i */
    public /* synthetic */ Object f340829i;

    /* renamed from: m */
    public final /* synthetic */ w f340830m;

    /* renamed from: n */
    public int f340831n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Continuation continuation) {
        super(continuation);
        this.f340830m = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f340829i = obj;
        this.f340831n |= Integer.MIN_VALUE;
        return this.f340830m.a(null, null, null, this);
    }
}
