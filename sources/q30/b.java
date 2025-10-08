package q30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public Object f332811d;

    /* renamed from: e */
    public Object f332812e;

    /* renamed from: f */
    public Object f332813f;

    /* renamed from: g */
    public long f332814g;

    /* renamed from: h */
    public /* synthetic */ Object f332815h;

    /* renamed from: i */
    public final /* synthetic */ f f332816i;

    /* renamed from: m */
    public int f332817m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, Continuation continuation) {
        super(continuation);
        this.f332816i = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f332815h = obj;
        this.f332817m |= Integer.MIN_VALUE;
        return this.f332816i.I3(null, this);
    }
}
