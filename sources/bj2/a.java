package bj2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f16464d;

    /* renamed from: e */
    public /* synthetic */ Object f16465e;

    /* renamed from: f */
    public final /* synthetic */ b f16466f;

    /* renamed from: g */
    public int f16467g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f16466f = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f16465e = obj;
        this.f16467g |= Integer.MIN_VALUE;
        return this.f16466f.b(this);
    }
}
