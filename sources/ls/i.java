package ls;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f299398d;

    /* renamed from: e */
    public Object f299399e;

    /* renamed from: f */
    public Object f299400f;

    /* renamed from: g */
    public Object f299401g;

    /* renamed from: h */
    public Object f299402h;

    /* renamed from: i */
    public /* synthetic */ Object f299403i;

    /* renamed from: m */
    public final /* synthetic */ j f299404m;

    /* renamed from: n */
    public int f299405n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f299404m = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299403i = obj;
        this.f299405n |= Integer.MIN_VALUE;
        return this.f299404m.i(null, null, this);
    }
}
