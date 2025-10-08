package ko2;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f292651d;

    /* renamed from: e */
    public final /* synthetic */ k f292652e;

    /* renamed from: f */
    public int f292653f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(continuation);
        this.f292652e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292651d = obj;
        this.f292653f |= Integer.MIN_VALUE;
        return this.f292652e.e(null, this);
    }
}
