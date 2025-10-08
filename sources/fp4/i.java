package fp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f232639d;

    /* renamed from: e */
    public Object f232640e;

    /* renamed from: f */
    public /* synthetic */ Object f232641f;

    /* renamed from: g */
    public final /* synthetic */ k f232642g;

    /* renamed from: h */
    public int f232643h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(continuation);
        this.f232642g = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f232641f = obj;
        this.f232643h |= Integer.MIN_VALUE;
        return this.f232642g.L3(null, this);
    }
}
