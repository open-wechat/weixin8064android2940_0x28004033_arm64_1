package cm0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f25048d;

    /* renamed from: e */
    public /* synthetic */ Object f25049e;

    /* renamed from: f */
    public final /* synthetic */ p f25050f;

    /* renamed from: g */
    public int f25051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p pVar, Continuation continuation) {
        super(continuation);
        this.f25050f = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f25049e = obj;
        this.f25051g |= Integer.MIN_VALUE;
        return this.f25050f.i(null, this);
    }
}
