package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f343191d;

    /* renamed from: e, reason: collision with root package name */
    public Object f343192e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f343193f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o2 f343194g;

    /* renamed from: h, reason: collision with root package name */
    public int f343195h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(o2 o2Var, Continuation continuation) {
        super(continuation);
        this.f343194g = o2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f343193f = obj;
        this.f343195h |= Integer.MIN_VALUE;
        return this.f343194g.g4(null, null, this);
    }
}
