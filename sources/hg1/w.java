package hg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class w extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f261445d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f261446e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f261447f;

    /* renamed from: g, reason: collision with root package name */
    public int f261448g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, Continuation continuation) {
        super(continuation);
        this.f261447f = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f261446e = obj;
        this.f261448g |= Integer.MIN_VALUE;
        return this.f261447f.f(null, this);
    }
}
