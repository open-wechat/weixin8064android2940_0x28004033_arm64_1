package xq1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f426919d;

    /* renamed from: e */
    public /* synthetic */ Object f426920e;

    /* renamed from: f */
    public final /* synthetic */ m f426921f;

    /* renamed from: g */
    public int f426922g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Continuation continuation) {
        super(continuation);
        this.f426921f = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f426920e = obj;
        this.f426922g |= Integer.MIN_VALUE;
        return this.f426921f.b(this);
    }
}
