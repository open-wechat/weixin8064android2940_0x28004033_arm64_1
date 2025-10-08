package f00;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f224753d;

    /* renamed from: e */
    public Object f224754e;

    /* renamed from: f */
    public Object f224755f;

    /* renamed from: i */
    public /* synthetic */ Object f224756i;

    /* renamed from: m */
    public final /* synthetic */ h f224757m;

    /* renamed from: n */
    public int f224758n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Continuation continuation) {
        super(continuation);
        this.f224757m = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f224756i = obj;
        this.f224758n |= Integer.MIN_VALUE;
        return this.f224757m.I3(null, null, null, null, this);
    }
}
