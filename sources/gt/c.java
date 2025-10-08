package gt;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f255614d;

    /* renamed from: e */
    public Object f255615e;

    /* renamed from: f */
    public Object f255616f;

    /* renamed from: g */
    public Object f255617g;

    /* renamed from: h */
    public Object f255618h;

    /* renamed from: i */
    public /* synthetic */ Object f255619i;

    /* renamed from: m */
    public final /* synthetic */ d f255620m;

    /* renamed from: n */
    public int f255621n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f255620m = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f255619i = obj;
        this.f255621n |= Integer.MIN_VALUE;
        return this.f255620m.I3(null, this);
    }
}
