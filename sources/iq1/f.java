package iq1;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f271999d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f272000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f272001f;

    /* renamed from: g, reason: collision with root package name */
    public int f272002g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, Continuation continuation) {
        super(continuation);
        this.f272001f = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272000e = obj;
        this.f272002g |= Integer.MIN_VALUE;
        return l.h(this.f272001f, this);
    }
}
