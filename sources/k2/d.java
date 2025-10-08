package k2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f285720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f285721e;

    /* renamed from: f, reason: collision with root package name */
    public int f285722f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.f285721e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f285720d = obj;
        this.f285722f |= Integer.MIN_VALUE;
        return this.f285721e.c(0L, this);
    }
}
