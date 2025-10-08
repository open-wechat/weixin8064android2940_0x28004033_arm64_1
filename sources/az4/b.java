package az4;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b extends vh5.d {

    /* renamed from: d */
    public int f10481d;

    /* renamed from: e */
    public long f10482e;

    /* renamed from: f */
    public /* synthetic */ Object f10483f;

    /* renamed from: g */
    public final /* synthetic */ d f10484g;

    /* renamed from: h */
    public int f10485h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Continuation continuation) {
        super(continuation);
        this.f10484g = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f10483f = obj;
        this.f10485h |= Integer.MIN_VALUE;
        return d.a(this.f10484g, null, 0, null, null, 0L, null, this);
    }
}
