package v53;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f378783d;

    /* renamed from: e, reason: collision with root package name */
    public Object f378784e;

    /* renamed from: f, reason: collision with root package name */
    public Object f378785f;

    /* renamed from: g, reason: collision with root package name */
    public int f378786g;

    /* renamed from: h, reason: collision with root package name */
    public int f378787h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f378788i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f378789m;

    /* renamed from: n, reason: collision with root package name */
    public int f378790n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Continuation continuation) {
        super(continuation);
        this.f378789m = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f378788i = obj;
        this.f378790n |= Integer.MIN_VALUE;
        return g.a(this.f378789m, null, this);
    }
}
