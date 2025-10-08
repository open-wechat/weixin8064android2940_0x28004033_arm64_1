package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class iu extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f430927d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430928e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f430929f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ju f430930g;

    /* renamed from: h, reason: collision with root package name */
    public int f430931h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu(ju juVar, Continuation continuation) {
        super(continuation);
        this.f430930g = juVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f430929f = obj;
        this.f430931h |= Integer.MIN_VALUE;
        return ju.P3(this.f430930g, null, this);
    }
}
