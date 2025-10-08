package bd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f14340d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14341e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14342f;

    /* renamed from: g, reason: collision with root package name */
    public Object f14343g;

    /* renamed from: h, reason: collision with root package name */
    public Object f14344h;

    /* renamed from: i, reason: collision with root package name */
    public Object f14345i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f14346m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p1 f14347n;

    /* renamed from: o, reason: collision with root package name */
    public int f14348o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f14347n = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f14346m = obj;
        this.f14348o |= Integer.MIN_VALUE;
        return this.f14347n.w(null, null, null, null, this);
    }
}
