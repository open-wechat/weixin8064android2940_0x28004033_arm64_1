package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r9 extends vh5.d {

    /* renamed from: d */
    public Object f348313d;

    /* renamed from: e */
    public Object f348314e;

    /* renamed from: f */
    public /* synthetic */ Object f348315f;

    /* renamed from: g */
    public final /* synthetic */ la f348316g;

    /* renamed from: h */
    public int f348317h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(la laVar, Continuation continuation) {
        super(continuation);
        this.f348316g = laVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348315f = obj;
        this.f348317h |= Integer.MIN_VALUE;
        return la.O3(this.f348316g, null, this);
    }
}
