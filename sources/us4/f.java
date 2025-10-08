package us4;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f375412d;

    /* renamed from: e */
    public Object f375413e;

    /* renamed from: f */
    public Object f375414f;

    /* renamed from: g */
    public /* synthetic */ Object f375415g;

    /* renamed from: h */
    public final /* synthetic */ h f375416h;

    /* renamed from: i */
    public int f375417i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, Continuation continuation) {
        super(continuation);
        this.f375416h = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f375415g = obj;
        this.f375417i |= Integer.MIN_VALUE;
        return this.f375416h.d(null, this);
    }
}
