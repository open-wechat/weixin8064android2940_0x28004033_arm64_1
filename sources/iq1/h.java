package iq1;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f272005d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f272006e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f272007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f272008g;

    /* renamed from: h, reason: collision with root package name */
    public int f272009h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Continuation continuation) {
        super(continuation);
        this.f272008g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272007f = obj;
        this.f272009h |= Integer.MIN_VALUE;
        return l.k(this.f272008g, false, this);
    }
}
