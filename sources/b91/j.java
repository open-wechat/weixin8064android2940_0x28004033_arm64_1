package b91;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f13194d;

    /* renamed from: e */
    public Object f13195e;

    /* renamed from: f */
    public boolean f13196f;

    /* renamed from: g */
    public int f13197g;

    /* renamed from: h */
    public /* synthetic */ Object f13198h;

    /* renamed from: i */
    public final /* synthetic */ l f13199i;

    /* renamed from: m */
    public int f13200m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Continuation continuation) {
        super(continuation);
        this.f13199i = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f13198h = obj;
        this.f13200m |= Integer.MIN_VALUE;
        return this.f13199i.a(null, this);
    }
}
