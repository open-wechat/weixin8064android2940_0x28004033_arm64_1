package v53;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f378776d;

    /* renamed from: e */
    public Object f378777e;

    /* renamed from: f */
    public int f378778f;

    /* renamed from: g */
    public int f378779g;

    /* renamed from: h */
    public /* synthetic */ Object f378780h;

    /* renamed from: i */
    public final /* synthetic */ g f378781i;

    /* renamed from: m */
    public int f378782m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, Continuation continuation) {
        super(continuation);
        this.f378781i = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f378780h = obj;
        this.f378782m |= Integer.MIN_VALUE;
        return this.f378781i.b(0, 0, this);
    }
}
