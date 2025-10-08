package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class ia extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f299698d;

    /* renamed from: e, reason: collision with root package name */
    public Object f299699e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f299700f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vb f299701g;

    /* renamed from: h, reason: collision with root package name */
    public int f299702h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(vb vbVar, Continuation continuation) {
        super(continuation);
        this.f299701g = vbVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f299700f = obj;
        this.f299702h |= Integer.MIN_VALUE;
        return this.f299701g.w(null, this);
    }
}
