package tl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f365557d;

    /* renamed from: e, reason: collision with root package name */
    public Object f365558e;

    /* renamed from: f, reason: collision with root package name */
    public Object f365559f;

    /* renamed from: g, reason: collision with root package name */
    public Object f365560g;

    /* renamed from: h, reason: collision with root package name */
    public Object f365561h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f365562i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f365563m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ s f365564n;

    /* renamed from: o, reason: collision with root package name */
    public int f365565o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, Continuation continuation) {
        super(continuation);
        this.f365564n = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f365563m = obj;
        this.f365565o |= Integer.MIN_VALUE;
        return this.f365564n.e(null, null, false, null, this);
    }
}
