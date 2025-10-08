package k2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f285717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f285718e;

    /* renamed from: f, reason: collision with root package name */
    public int f285719f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Continuation continuation) {
        super(continuation);
        this.f285718e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f285717d = obj;
        this.f285719f |= Integer.MIN_VALUE;
        return this.f285718e.a(0L, 0L, this);
    }
}
