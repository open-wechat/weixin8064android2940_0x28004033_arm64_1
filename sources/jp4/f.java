package jp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f281851d;

    /* renamed from: e */
    public Object f281852e;

    /* renamed from: f */
    public Object f281853f;

    /* renamed from: g */
    public /* synthetic */ Object f281854g;

    /* renamed from: h */
    public final /* synthetic */ g f281855h;

    /* renamed from: i */
    public int f281856i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f281855h = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f281854g = obj;
        this.f281856i |= Integer.MIN_VALUE;
        return this.f281855h.i(null, null, this);
    }
}
