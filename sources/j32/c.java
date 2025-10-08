package j32;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f276516d;

    /* renamed from: e */
    public boolean f276517e;

    /* renamed from: f */
    public /* synthetic */ Object f276518f;

    /* renamed from: g */
    public final /* synthetic */ d f276519g;

    /* renamed from: h */
    public int f276520h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f276519g = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f276518f = obj;
        this.f276520h |= Integer.MIN_VALUE;
        return this.f276519g.i(false, this);
    }
}
