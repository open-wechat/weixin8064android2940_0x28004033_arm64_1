package ks;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f293835d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f293836e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f293837f;

    /* renamed from: g, reason: collision with root package name */
    public int f293838g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Continuation continuation) {
        super(continuation);
        this.f293837f = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293836e = obj;
        this.f293838g |= Integer.MIN_VALUE;
        return this.f293837f.e(null, null, this);
    }
}
