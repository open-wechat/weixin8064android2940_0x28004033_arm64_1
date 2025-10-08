package k72;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f286812d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f286813e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f286814f;

    /* renamed from: g, reason: collision with root package name */
    public int f286815g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f286814f = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f286813e = obj;
        this.f286815g |= Integer.MIN_VALUE;
        return this.f286814f.c4(null, null, this);
    }
}
