package tw;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class r extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f367384d;

    /* renamed from: e, reason: collision with root package name */
    public Object f367385e;

    /* renamed from: f, reason: collision with root package name */
    public Object f367386f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f367387g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f367388h;

    /* renamed from: i, reason: collision with root package name */
    public int f367389i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(w wVar, Continuation continuation) {
        super(continuation);
        this.f367388h = wVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f367387g = obj;
        this.f367389i |= Integer.MIN_VALUE;
        return w.c(this.f367388h, null, this);
    }
}
