package lp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f299014d;

    /* renamed from: e */
    public Object f299015e;

    /* renamed from: f */
    public /* synthetic */ Object f299016f;

    /* renamed from: g */
    public final /* synthetic */ f f299017g;

    /* renamed from: h */
    public int f299018h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, Continuation continuation) {
        super(continuation);
        this.f299017g = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299016f = obj;
        this.f299018h |= Integer.MIN_VALUE;
        return f.a(this.f299017g, null, this);
    }
}
