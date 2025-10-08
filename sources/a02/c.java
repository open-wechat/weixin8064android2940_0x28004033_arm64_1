package a02;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f65d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f66e;

    /* renamed from: f, reason: collision with root package name */
    public int f67f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar, Continuation continuation) {
        super(continuation);
        this.f66e = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f65d = obj;
        this.f67f |= Integer.MIN_VALUE;
        return this.f66e.I3(null, this);
    }
}
