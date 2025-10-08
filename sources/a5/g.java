package a5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1040d;

    /* renamed from: e, reason: collision with root package name */
    public int f1041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f1042f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Continuation continuation) {
        super(continuation);
        this.f1042f = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1040d = obj;
        this.f1041e |= Integer.MIN_VALUE;
        return this.f1042f.h(null, this);
    }
}
