package p62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j5 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f324858d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f324859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l8 f324860f;

    /* renamed from: g, reason: collision with root package name */
    public int f324861g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(l8 l8Var, Continuation continuation) {
        super(continuation);
        this.f324860f = l8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f324859e = obj;
        this.f324861g |= Integer.MIN_VALUE;
        return l8.C3(this.f324860f, this);
    }
}
