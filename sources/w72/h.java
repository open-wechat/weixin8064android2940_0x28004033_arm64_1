package w72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f389541d;

    /* renamed from: e */
    public Object f389542e;

    /* renamed from: f */
    public Object f389543f;

    /* renamed from: g */
    public Object f389544g;

    /* renamed from: h */
    public /* synthetic */ Object f389545h;

    /* renamed from: i */
    public final /* synthetic */ m f389546i;

    /* renamed from: m */
    public int f389547m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Continuation continuation) {
        super(continuation);
        this.f389546i = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389545h = obj;
        this.f389547m |= Integer.MIN_VALUE;
        return this.f389546i.j(null, null, null, this);
    }
}
