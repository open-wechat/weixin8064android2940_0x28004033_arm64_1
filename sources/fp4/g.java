package fp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f232634d;

    /* renamed from: e */
    public /* synthetic */ Object f232635e;

    /* renamed from: f */
    public final /* synthetic */ k f232636f;

    /* renamed from: g */
    public int f232637g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Continuation continuation) {
        super(continuation);
        this.f232636f = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f232635e = obj;
        this.f232637g |= Integer.MIN_VALUE;
        return this.f232636f.K3(null, this);
    }
}
