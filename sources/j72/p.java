package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f278297d;

    /* renamed from: e, reason: collision with root package name */
    public Object f278298e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f278299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f278300g;

    /* renamed from: h, reason: collision with root package name */
    public int f278301h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(continuation);
        this.f278300g = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278299f = obj;
        this.f278301h |= Integer.MIN_VALUE;
        return q.c(this.f278300g, null, this);
    }
}
