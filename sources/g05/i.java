package g05;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f234769d;

    /* renamed from: e */
    public final /* synthetic */ k f234770e;

    /* renamed from: f */
    public int f234771f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(continuation);
        this.f234770e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f234769d = obj;
        this.f234771f |= Integer.MIN_VALUE;
        return this.f234770e.b(null, this);
    }
}
