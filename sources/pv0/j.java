package pv0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f331072d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f331073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f331074f;

    /* renamed from: g, reason: collision with root package name */
    public int f331075g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Continuation continuation) {
        super(continuation);
        this.f331074f = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f331073e = obj;
        this.f331075g |= Integer.MIN_VALUE;
        return l.a(this.f331074f, null, 0, this);
    }
}
