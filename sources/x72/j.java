package x72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f421213d;

    /* renamed from: e */
    public int f421214e;

    /* renamed from: f */
    public /* synthetic */ Object f421215f;

    /* renamed from: g */
    public final /* synthetic */ l f421216g;

    /* renamed from: h */
    public int f421217h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Continuation continuation) {
        super(continuation);
        this.f421216g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f421215f = obj;
        this.f421217h |= Integer.MIN_VALUE;
        return l.N3(this.f421216g, 0, this);
    }
}
