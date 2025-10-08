package y30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f428852d;

    /* renamed from: e */
    public Object f428853e;

    /* renamed from: f */
    public Object f428854f;

    /* renamed from: g */
    public Object f428855g;

    /* renamed from: h */
    public Object f428856h;

    /* renamed from: i */
    public Object f428857i;

    /* renamed from: m */
    public Object f428858m;

    /* renamed from: n */
    public Object f428859n;

    /* renamed from: o */
    public Object f428860o;

    /* renamed from: p */
    public int f428861p;

    /* renamed from: q */
    public /* synthetic */ Object f428862q;

    /* renamed from: r */
    public final /* synthetic */ m f428863r;

    /* renamed from: s */
    public int f428864s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar, Continuation continuation) {
        super(continuation);
        this.f428863r = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f428862q = obj;
        this.f428864s |= Integer.MIN_VALUE;
        return m.I3(this.f428863r, null, null, null, false, 0, this);
    }
}
