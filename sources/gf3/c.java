package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f237987d;

    /* renamed from: e, reason: collision with root package name */
    public Object f237988e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f237989f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f237990g;

    /* renamed from: h, reason: collision with root package name */
    public int f237991h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar, Continuation continuation) {
        super(continuation);
        this.f237990g = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f237989f = obj;
        this.f237991h |= Integer.MIN_VALUE;
        return j.b(this.f237990g, this);
    }
}
