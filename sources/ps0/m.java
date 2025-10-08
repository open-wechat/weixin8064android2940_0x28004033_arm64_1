package ps0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f330467d;

    /* renamed from: e, reason: collision with root package name */
    public Object f330468e;

    /* renamed from: f, reason: collision with root package name */
    public Object f330469f;

    /* renamed from: g, reason: collision with root package name */
    public Object f330470g;

    /* renamed from: h, reason: collision with root package name */
    public Object f330471h;

    /* renamed from: i, reason: collision with root package name */
    public Object f330472i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f330473m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o f330474n;

    /* renamed from: o, reason: collision with root package name */
    public int f330475o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Continuation continuation) {
        super(continuation);
        this.f330474n = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f330473m = obj;
        this.f330475o |= Integer.MIN_VALUE;
        return this.f330474n.f(this);
    }
}
