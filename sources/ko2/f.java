package ko2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f292615d;

    /* renamed from: e */
    public Object f292616e;

    /* renamed from: f */
    public /* synthetic */ Object f292617f;

    /* renamed from: g */
    public final /* synthetic */ k f292618g;

    /* renamed from: h */
    public int f292619h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, Continuation continuation) {
        super(continuation);
        this.f292618g = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292617f = obj;
        this.f292619h |= Integer.MIN_VALUE;
        return this.f292618g.a(null, null, this);
    }
}
