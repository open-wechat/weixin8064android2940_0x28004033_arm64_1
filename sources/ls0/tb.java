package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class tb extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f300029d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f300030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vb f300031f;

    /* renamed from: g, reason: collision with root package name */
    public int f300032g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(vb vbVar, Continuation continuation) {
        super(continuation);
        this.f300031f = vbVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f300030e = obj;
        this.f300032g |= Integer.MIN_VALUE;
        return this.f300031f.a0(false, this);
    }
}
