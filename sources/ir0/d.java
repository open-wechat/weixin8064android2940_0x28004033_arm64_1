package ir0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f272083d;

    /* renamed from: e, reason: collision with root package name */
    public Object f272084e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f272085f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f272086g;

    /* renamed from: h, reason: collision with root package name */
    public int f272087h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, Continuation continuation) {
        super(continuation);
        this.f272086g = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272085f = obj;
        this.f272087h |= Integer.MIN_VALUE;
        return this.f272086g.a(null, this);
    }
}
