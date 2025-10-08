package wl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public Object f393370d;

    /* renamed from: e */
    public int f393371e;

    /* renamed from: f */
    public int f393372f;

    /* renamed from: g */
    public int f393373g;

    /* renamed from: h */
    public boolean f393374h;

    /* renamed from: i */
    public /* synthetic */ Object f393375i;

    /* renamed from: m */
    public final /* synthetic */ t f393376m;

    /* renamed from: n */
    public int f393377n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, Continuation continuation) {
        super(continuation);
        this.f393376m = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f393375i = obj;
        this.f393377n |= Integer.MIN_VALUE;
        return t.J(this.f393376m, 0, 0, 0, false, this);
    }
}
