package c83;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f20844d;

    /* renamed from: e */
    public /* synthetic */ Object f20845e;

    /* renamed from: f */
    public final /* synthetic */ d f20846f;

    /* renamed from: g */
    public int f20847g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f20846f = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f20845e = obj;
        this.f20847g |= Integer.MIN_VALUE;
        return this.f20846f.b(this);
    }
}
