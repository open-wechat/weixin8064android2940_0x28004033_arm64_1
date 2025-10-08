package fi0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f229456d;

    /* renamed from: e */
    public Object f229457e;

    /* renamed from: f */
    public Object f229458f;

    /* renamed from: g */
    public Object f229459g;

    /* renamed from: h */
    public Object f229460h;

    /* renamed from: i */
    public Object f229461i;

    /* renamed from: m */
    public Object f229462m;

    /* renamed from: n */
    public Object f229463n;

    /* renamed from: o */
    public Object f229464o;

    /* renamed from: p */
    public Object f229465p;

    /* renamed from: q */
    public int f229466q;

    /* renamed from: r */
    public /* synthetic */ Object f229467r;

    /* renamed from: s */
    public final /* synthetic */ s f229468s;

    /* renamed from: t */
    public int f229469t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(s sVar, Continuation continuation) {
        super(continuation);
        this.f229468s = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f229467r = obj;
        this.f229469t |= Integer.MIN_VALUE;
        return this.f229468s.a(null, null, this);
    }
}
