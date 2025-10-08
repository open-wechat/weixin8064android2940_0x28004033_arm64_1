package vl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f384168d;

    /* renamed from: e, reason: collision with root package name */
    public Object f384169e;

    /* renamed from: f, reason: collision with root package name */
    public int f384170f;

    /* renamed from: g, reason: collision with root package name */
    public int f384171g;

    /* renamed from: h, reason: collision with root package name */
    public int f384172h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f384173i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f384174m;

    /* renamed from: n, reason: collision with root package name */
    public int f384175n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, Continuation continuation) {
        super(continuation);
        this.f384174m = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f384173i = obj;
        this.f384175n |= Integer.MIN_VALUE;
        return f.E(this.f384174m, 0, 0, 0, false, this);
    }
}
