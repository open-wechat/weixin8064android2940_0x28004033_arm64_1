package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f343162d;

    /* renamed from: e, reason: collision with root package name */
    public Object f343163e;

    /* renamed from: f, reason: collision with root package name */
    public Object f343164f;

    /* renamed from: g, reason: collision with root package name */
    public Object f343165g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f343166h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o2 f343167i;

    /* renamed from: m, reason: collision with root package name */
    public int f343168m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(o2 o2Var, Continuation continuation) {
        super(continuation);
        this.f343167i = o2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f343166h = obj;
        this.f343168m |= Integer.MIN_VALUE;
        return this.f343167i.f4(null, null, this);
    }
}
