package tq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f366526d;

    /* renamed from: e */
    public Object f366527e;

    /* renamed from: f */
    public Object f366528f;

    /* renamed from: g */
    public Object f366529g;

    /* renamed from: h */
    public /* synthetic */ Object f366530h;

    /* renamed from: i */
    public final /* synthetic */ g f366531i;

    /* renamed from: m */
    public int f366532m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f366531i = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f366530h = obj;
        this.f366532m |= Integer.MIN_VALUE;
        return g.i(this.f366531i, null, null, this);
    }
}
