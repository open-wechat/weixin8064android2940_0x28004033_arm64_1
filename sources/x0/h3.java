package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f418768d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f418770f;

    /* renamed from: g, reason: collision with root package name */
    public int f418771g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(m3 m3Var, Continuation continuation) {
        super(continuation);
        this.f418770f = m3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f418769e = obj;
        this.f418771g |= Integer.MIN_VALUE;
        return this.f418770f.b(0L, this);
    }
}
