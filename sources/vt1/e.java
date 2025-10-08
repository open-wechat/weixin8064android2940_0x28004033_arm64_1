package vt1;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f386023d;

    /* renamed from: e */
    public Object f386024e;

    /* renamed from: f */
    public /* synthetic */ Object f386025f;

    /* renamed from: g */
    public final /* synthetic */ s f386026g;

    /* renamed from: h */
    public int f386027h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(s sVar, Continuation continuation) {
        super(continuation);
        this.f386026g = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f386025f = obj;
        this.f386027h |= Integer.MIN_VALUE;
        return this.f386026g.e(null, this);
    }
}
