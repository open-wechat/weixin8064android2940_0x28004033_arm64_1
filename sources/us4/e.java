package us4;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f375406d;

    /* renamed from: e */
    public Object f375407e;

    /* renamed from: f */
    public Object f375408f;

    /* renamed from: g */
    public /* synthetic */ Object f375409g;

    /* renamed from: h */
    public final /* synthetic */ h f375410h;

    /* renamed from: i */
    public int f375411i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, Continuation continuation) {
        super(continuation);
        this.f375410h = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f375409g = obj;
        this.f375411i |= Integer.MIN_VALUE;
        return this.f375410h.c(null, this);
    }
}
