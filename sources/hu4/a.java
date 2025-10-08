package hu4;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f265246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f265247e;

    /* renamed from: f, reason: collision with root package name */
    public int f265248f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f265247e = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f265246d = obj;
        this.f265248f |= Integer.MIN_VALUE;
        return this.f265247e.k(0L, 0, this);
    }
}
