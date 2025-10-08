package pz4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f331947d;

    /* renamed from: e */
    public final /* synthetic */ g f331948e;

    /* renamed from: f */
    public int f331949f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, Continuation continuation) {
        super(continuation);
        this.f331948e = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f331947d = obj;
        this.f331949f |= Integer.MIN_VALUE;
        return this.f331948e.aa(null, null, this);
    }
}
