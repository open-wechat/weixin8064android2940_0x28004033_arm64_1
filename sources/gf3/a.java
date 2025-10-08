package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f237978d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f237979e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f237980f;

    /* renamed from: g, reason: collision with root package name */
    public int f237981g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(j jVar, Continuation continuation) {
        super(continuation);
        this.f237980f = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f237979e = obj;
        this.f237981g |= Integer.MIN_VALUE;
        return j.a(this.f237980f, this);
    }
}
