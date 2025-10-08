package mr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f306302d;

    /* renamed from: e */
    public /* synthetic */ Object f306303e;

    /* renamed from: f */
    public final /* synthetic */ m f306304f;

    /* renamed from: g */
    public int f306305g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Continuation continuation) {
        super(continuation);
        this.f306304f = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f306303e = obj;
        this.f306305g |= Integer.MIN_VALUE;
        return this.f306304f.a(null, this);
    }
}
