package rp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f347674d;

    /* renamed from: e */
    public Object f347675e;

    /* renamed from: f */
    public /* synthetic */ Object f347676f;

    /* renamed from: g */
    public final /* synthetic */ e f347677g;

    /* renamed from: h */
    public int f347678h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Continuation continuation) {
        super(continuation);
        this.f347677g = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347676f = obj;
        this.f347678h |= Integer.MIN_VALUE;
        return this.f347677g.c(null, null, null, this);
    }
}
