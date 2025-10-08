package ld0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f297521d;

    /* renamed from: e */
    public /* synthetic */ Object f297522e;

    /* renamed from: f */
    public final /* synthetic */ n f297523f;

    /* renamed from: g */
    public int f297524g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, Continuation continuation) {
        super(continuation);
        this.f297523f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f297522e = obj;
        this.f297524g |= Integer.MIN_VALUE;
        return this.f297523f.a(this);
    }
}
