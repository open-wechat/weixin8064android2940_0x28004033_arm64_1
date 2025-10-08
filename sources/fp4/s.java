package fp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f232667d;

    /* renamed from: e, reason: collision with root package name */
    public Object f232668e;

    /* renamed from: f, reason: collision with root package name */
    public Object f232669f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f232670g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f232671h;

    /* renamed from: i, reason: collision with root package name */
    public int f232672i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, Continuation continuation) {
        super(continuation);
        this.f232671h = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f232670g = obj;
        this.f232672i |= Integer.MIN_VALUE;
        return u.J3(this.f232671h, null, this);
    }
}
