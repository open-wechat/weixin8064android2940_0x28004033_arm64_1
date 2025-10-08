package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282992d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f282993e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282994f;

    /* renamed from: g, reason: collision with root package name */
    public int f282995g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282994f = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282993e = obj;
        this.f282995g |= Integer.MIN_VALUE;
        return this.f282994f.P(null, null, null, null, this);
    }
}
