package np0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f313250d;

    /* renamed from: e, reason: collision with root package name */
    public Object f313251e;

    /* renamed from: f, reason: collision with root package name */
    public Object f313252f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f313253g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j2 f313254h;

    /* renamed from: i, reason: collision with root package name */
    public int f313255i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(j2 j2Var, Continuation continuation) {
        super(continuation);
        this.f313254h = j2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f313253g = obj;
        this.f313255i |= Integer.MIN_VALUE;
        return j2.f4(this.f313254h, null, this);
    }
}
