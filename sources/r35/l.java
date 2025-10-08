package r35;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l extends vh5.d {

    /* renamed from: d */
    public Object f341855d;

    /* renamed from: e */
    public Object f341856e;

    /* renamed from: f */
    public Object f341857f;

    /* renamed from: g */
    public Object f341858g;

    /* renamed from: h */
    public /* synthetic */ Object f341859h;

    /* renamed from: i */
    public final /* synthetic */ n f341860i;

    /* renamed from: m */
    public int f341861m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Continuation continuation) {
        super(continuation);
        this.f341860i = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f341859h = obj;
        this.f341861m |= Integer.MIN_VALUE;
        return this.f341860i.a(null, null, this);
    }
}
