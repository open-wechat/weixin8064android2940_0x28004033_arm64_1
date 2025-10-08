package pc4;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f326540d;

    /* renamed from: e */
    public /* synthetic */ Object f326541e;

    /* renamed from: f */
    public final /* synthetic */ b f326542f;

    /* renamed from: g */
    public int f326543g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f326542f = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f326541e = obj;
        this.f326543g |= Integer.MIN_VALUE;
        return this.f326542f.a(null, null, this);
    }
}
