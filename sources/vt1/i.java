package vt1;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f386033d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f386034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f386035f;

    /* renamed from: g, reason: collision with root package name */
    public int f386036g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(s sVar, Continuation continuation) {
        super(continuation);
        this.f386035f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f386034e = obj;
        this.f386036g |= Integer.MIN_VALUE;
        return s.f(this.f386035f, this);
    }
}
