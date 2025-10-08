package w64;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f389418d;

    /* renamed from: e */
    public Object f389419e;

    /* renamed from: f */
    public boolean f389420f;

    /* renamed from: g */
    public /* synthetic */ Object f389421g;

    /* renamed from: h */
    public final /* synthetic */ l f389422h;

    /* renamed from: i */
    public int f389423i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Continuation continuation) {
        super(continuation);
        this.f389422h = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389421g = obj;
        this.f389423i |= Integer.MIN_VALUE;
        return this.f389422h.a(null, null, null, false, false, this);
    }
}
