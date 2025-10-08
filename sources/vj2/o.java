package vj2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public Object f383432d;

    /* renamed from: e */
    public /* synthetic */ Object f383433e;

    /* renamed from: f */
    public final /* synthetic */ u f383434f;

    /* renamed from: g */
    public int f383435g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar, Continuation continuation) {
        super(continuation);
        this.f383434f = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f383433e = obj;
        this.f383435g |= Integer.MIN_VALUE;
        return this.f383434f.j(0, null, false, this);
    }
}
