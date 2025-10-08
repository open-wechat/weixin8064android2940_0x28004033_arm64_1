package cg3;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f23665d;

    /* renamed from: e */
    public int f23666e;

    /* renamed from: f */
    public final /* synthetic */ d f23667f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f23667f = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f23665d = obj;
        this.f23666e |= Integer.MIN_VALUE;
        return this.f23667f.emit(null, this);
    }
}
