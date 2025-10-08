package a5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1022d;

    /* renamed from: e, reason: collision with root package name */
    public int f1023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f1024f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1025g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, Continuation continuation) {
        super(continuation);
        this.f1024f = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1022d = obj;
        this.f1023e |= Integer.MIN_VALUE;
        return this.f1024f.e(null, this);
    }
}
