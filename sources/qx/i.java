package qx;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class i extends vh5.d {
    public int L;

    /* renamed from: d */
    public Object f340792d;

    /* renamed from: e */
    public Object f340793e;

    /* renamed from: f */
    public Object f340794f;

    /* renamed from: g */
    public Object f340795g;

    /* renamed from: h */
    public Object f340796h;

    /* renamed from: i */
    public /* synthetic */ Object f340797i;

    /* renamed from: m */
    public final /* synthetic */ l f340798m;

    /* renamed from: n */
    public int f340799n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, Continuation continuation) {
        super(continuation);
        this.f340798m = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f340797i = obj;
        this.f340799n |= Integer.MIN_VALUE;
        return this.f340798m.a(null, null, null, null, null, null, null, this);
    }
}
