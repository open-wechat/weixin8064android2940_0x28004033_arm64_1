package lp3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f299067d;

    /* renamed from: e */
    public Object f299068e;

    /* renamed from: f */
    public Object f299069f;

    /* renamed from: g */
    public Object f299070g;

    /* renamed from: h */
    public /* synthetic */ Object f299071h;

    /* renamed from: i */
    public final /* synthetic */ g f299072i;

    /* renamed from: m */
    public int f299073m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, Continuation continuation) {
        super(continuation);
        this.f299072i = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299071h = obj;
        this.f299073m |= Integer.MIN_VALUE;
        return g.a(this.f299072i, null, null, this);
    }
}
