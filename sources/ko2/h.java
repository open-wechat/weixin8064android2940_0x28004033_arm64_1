package ko2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f292629d;

    /* renamed from: e */
    public Object f292630e;

    /* renamed from: f */
    public /* synthetic */ Object f292631f;

    /* renamed from: g */
    public final /* synthetic */ k f292632g;

    /* renamed from: h */
    public int f292633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, Continuation continuation) {
        super(continuation);
        this.f292632g = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292631f = obj;
        this.f292633h |= Integer.MIN_VALUE;
        return this.f292632g.c(null, null, this);
    }
}
