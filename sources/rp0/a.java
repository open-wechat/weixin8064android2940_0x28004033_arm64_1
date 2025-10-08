package rp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f347671d;

    /* renamed from: e */
    public final /* synthetic */ e f347672e;

    /* renamed from: f */
    public int f347673f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, Continuation continuation) {
        super(continuation);
        this.f347672e = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347671d = obj;
        this.f347673f |= Integer.MIN_VALUE;
        return this.f347672e.b(0, this);
    }
}
