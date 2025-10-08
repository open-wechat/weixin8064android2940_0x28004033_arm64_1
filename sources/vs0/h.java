package vs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f385775d;

    /* renamed from: e */
    public int f385776e;

    /* renamed from: f */
    public /* synthetic */ Object f385777f;

    /* renamed from: g */
    public final /* synthetic */ i f385778g;

    /* renamed from: h */
    public int f385779h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Continuation continuation) {
        super(continuation);
        this.f385778g = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f385777f = obj;
        this.f385779h |= Integer.MIN_VALUE;
        return this.f385778g.b(null, this);
    }
}
