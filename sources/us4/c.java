package us4;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f375399d;

    /* renamed from: e */
    public Object f375400e;

    /* renamed from: f */
    public Object f375401f;

    /* renamed from: g */
    public /* synthetic */ Object f375402g;

    /* renamed from: h */
    public final /* synthetic */ h f375403h;

    /* renamed from: i */
    public int f375404i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, Continuation continuation) {
        super(continuation);
        this.f375403h = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f375402g = obj;
        this.f375404i |= Integer.MIN_VALUE;
        return this.f375403h.a(this);
    }
}
