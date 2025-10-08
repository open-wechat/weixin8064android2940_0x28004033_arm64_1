package p62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f325001d;

    /* renamed from: e, reason: collision with root package name */
    public Object f325002e;

    /* renamed from: f, reason: collision with root package name */
    public int f325003f;

    /* renamed from: g, reason: collision with root package name */
    public int f325004g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f325005h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p1 f325006i;

    /* renamed from: m, reason: collision with root package name */
    public int f325007m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, Continuation continuation) {
        super(continuation);
        this.f325006i = p1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f325005h = obj;
        this.f325007m |= Integer.MIN_VALUE;
        return this.f325006i.s(0, null, null, 0, this);
    }
}
