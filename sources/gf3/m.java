package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f238035d;

    /* renamed from: e */
    public Object f238036e;

    /* renamed from: f */
    public Object f238037f;

    /* renamed from: g */
    public /* synthetic */ Object f238038g;

    /* renamed from: h */
    public final /* synthetic */ q f238039h;

    /* renamed from: i */
    public int f238040i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, Continuation continuation) {
        super(continuation);
        this.f238039h = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f238038g = obj;
        this.f238040i |= Integer.MIN_VALUE;
        return this.f238039h.b(null, this);
    }
}
