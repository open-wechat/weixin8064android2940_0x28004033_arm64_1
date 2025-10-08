package id2;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f269345d;

    /* renamed from: e, reason: collision with root package name */
    public Object f269346e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f269347f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f269348g;

    /* renamed from: h, reason: collision with root package name */
    public int f269349h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f269348g = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f269347f = obj;
        this.f269349h |= Integer.MIN_VALUE;
        return this.f269348g.a(this);
    }
}
