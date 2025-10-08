package j72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f278377d;

    /* renamed from: e, reason: collision with root package name */
    public Object f278378e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f278379f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f278380g;

    /* renamed from: h, reason: collision with root package name */
    public int f278381h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f278380g = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f278379f = obj;
        this.f278381h |= Integer.MIN_VALUE;
        return v0.a(this.f278380g, null, this);
    }
}
