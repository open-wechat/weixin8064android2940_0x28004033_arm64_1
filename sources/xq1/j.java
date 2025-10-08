package xq1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f426915d;

    /* renamed from: e */
    public /* synthetic */ Object f426916e;

    /* renamed from: f */
    public final /* synthetic */ m f426917f;

    /* renamed from: g */
    public int f426918g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, Continuation continuation) {
        super(continuation);
        this.f426917f = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426916e = obj;
        this.f426918g |= Integer.MIN_VALUE;
        return this.f426917f.a(null, this);
    }
}
