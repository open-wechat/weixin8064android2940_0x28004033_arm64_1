package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f237982d;

    /* renamed from: e, reason: collision with root package name */
    public Object f237983e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f237984f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f237985g;

    /* renamed from: h, reason: collision with root package name */
    public int f237986h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j jVar, Continuation continuation) {
        super(continuation);
        this.f237985g = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f237984f = obj;
        this.f237986h |= Integer.MIN_VALUE;
        return this.f237985g.e(this);
    }
}
