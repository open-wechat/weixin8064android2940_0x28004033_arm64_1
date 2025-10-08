package rp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f347679d;

    /* renamed from: e */
    public Object f347680e;

    /* renamed from: f */
    public Object f347681f;

    /* renamed from: g */
    public Object f347682g;

    /* renamed from: h */
    public /* synthetic */ Object f347683h;

    /* renamed from: i */
    public final /* synthetic */ e f347684i;

    /* renamed from: m */
    public int f347685m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Continuation continuation) {
        super(continuation);
        this.f347684i = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f347683h = obj;
        this.f347685m |= Integer.MIN_VALUE;
        return this.f347684i.d(null, null, null, this);
    }
}
