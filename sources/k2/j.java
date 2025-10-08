package k2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f285735d;

    /* renamed from: e */
    public long f285736e;

    /* renamed from: f */
    public /* synthetic */ Object f285737f;

    /* renamed from: g */
    public final /* synthetic */ k f285738g;

    /* renamed from: h */
    public int f285739h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(continuation);
        this.f285738g = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f285737f = obj;
        this.f285739h |= Integer.MIN_VALUE;
        return this.f285738g.c(0L, this);
    }
}
