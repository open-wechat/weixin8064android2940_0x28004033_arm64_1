package so1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f357667d;

    /* renamed from: e */
    public Object f357668e;

    /* renamed from: f */
    public /* synthetic */ Object f357669f;

    /* renamed from: g */
    public final /* synthetic */ k f357670g;

    /* renamed from: h */
    public int f357671h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(k kVar, Continuation continuation) {
        super(continuation);
        this.f357670g = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f357669f = obj;
        this.f357671h |= Integer.MIN_VALUE;
        return this.f357670g.c(null, this);
    }
}
