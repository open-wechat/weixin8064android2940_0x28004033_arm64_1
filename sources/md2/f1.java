package md2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f304025d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f304026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k4 f304027f;

    /* renamed from: g, reason: collision with root package name */
    public int f304028g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(k4 k4Var, Continuation continuation) {
        super(continuation);
        this.f304027f = k4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f304026e = obj;
        this.f304028g |= Integer.MIN_VALUE;
        return this.f304027f.K(null, null, this);
    }
}
