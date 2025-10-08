package fp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f232625d;

    /* renamed from: e */
    public Object f232626e;

    /* renamed from: f */
    public Object f232627f;

    /* renamed from: g */
    public /* synthetic */ Object f232628g;

    /* renamed from: h */
    public final /* synthetic */ k f232629h;

    /* renamed from: i */
    public int f232630i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar, Continuation continuation) {
        super(continuation);
        this.f232629h = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f232628g = obj;
        this.f232630i |= Integer.MIN_VALUE;
        return this.f232629h.I3(this);
    }
}
