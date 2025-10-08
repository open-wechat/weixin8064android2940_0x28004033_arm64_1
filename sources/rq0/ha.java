package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ha extends vh5.d {

    /* renamed from: d */
    public Object f348008d;

    /* renamed from: e */
    public Object f348009e;

    /* renamed from: f */
    public Object f348010f;

    /* renamed from: g */
    public /* synthetic */ Object f348011g;

    /* renamed from: h */
    public final /* synthetic */ la f348012h;

    /* renamed from: i */
    public int f348013i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(la laVar, Continuation continuation) {
        super(continuation);
        this.f348012h = laVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348011g = obj;
        this.f348013i |= Integer.MIN_VALUE;
        return this.f348012h.Y3(null, null, this);
    }
}
