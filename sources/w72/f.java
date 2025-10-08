package w72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f389535d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f389536e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f389537f;

    /* renamed from: g, reason: collision with root package name */
    public int f389538g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, Continuation continuation) {
        super(continuation);
        this.f389537f = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389536e = obj;
        this.f389538g |= Integer.MIN_VALUE;
        return this.f389537f.i(this);
    }
}
