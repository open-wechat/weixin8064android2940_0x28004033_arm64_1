package vi0;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f382063d;

    /* renamed from: e, reason: collision with root package name */
    public Object f382064e;

    /* renamed from: f, reason: collision with root package name */
    public Object f382065f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f382066g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d0 f382067h;

    /* renamed from: i, reason: collision with root package name */
    public int f382068i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f382067h = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f382066g = obj;
        this.f382068i |= Integer.MIN_VALUE;
        return this.f382067h.a(null, this);
    }
}
