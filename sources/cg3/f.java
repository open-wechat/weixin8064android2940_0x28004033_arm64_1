package cg3;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f23670d;

    /* renamed from: e */
    public int f23671e;

    /* renamed from: f */
    public final /* synthetic */ g f23672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f23672f = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f23670d = obj;
        this.f23671e |= Integer.MIN_VALUE;
        return this.f23672f.emit(null, this);
    }
}
