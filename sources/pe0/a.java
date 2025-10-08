package pe0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f326691d;

    /* renamed from: e */
    public final /* synthetic */ b f326692e;

    /* renamed from: f */
    public int f326693f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f326692e = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f326691d = obj;
        this.f326693f |= Integer.MIN_VALUE;
        return this.f326692e.a(null, this);
    }
}
