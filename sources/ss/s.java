package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f358515d;

    /* renamed from: e */
    public Object f358516e;

    /* renamed from: f */
    public Object f358517f;

    /* renamed from: g */
    public Object f358518g;

    /* renamed from: h */
    public /* synthetic */ Object f358519h;

    /* renamed from: i */
    public final /* synthetic */ t f358520i;

    /* renamed from: m */
    public int f358521m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Continuation continuation) {
        super(continuation);
        this.f358520i = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358519h = obj;
        this.f358521m |= Integer.MIN_VALUE;
        return this.f358520i.a(null, this);
    }
}
