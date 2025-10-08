package a5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1034d;

    /* renamed from: e, reason: collision with root package name */
    public int f1035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f1036f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Continuation continuation) {
        super(continuation);
        this.f1036f = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1034d = obj;
        this.f1035e |= Integer.MIN_VALUE;
        return this.f1036f.g(null, this);
    }
}
