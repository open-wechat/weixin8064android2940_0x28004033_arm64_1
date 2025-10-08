package o44;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class v extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f316517d;

    /* renamed from: e, reason: collision with root package name */
    public Object f316518e;

    /* renamed from: f, reason: collision with root package name */
    public Object f316519f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f316520g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x f316521h;

    /* renamed from: i, reason: collision with root package name */
    public int f316522i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, Continuation continuation) {
        super(continuation);
        this.f316521h = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f316520g = obj;
        this.f316522i |= Integer.MIN_VALUE;
        return x.a(this.f316521h, null, this);
    }
}
