package uz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f377006d;

    /* renamed from: e */
    public Object f377007e;

    /* renamed from: f */
    public Object f377008f;

    /* renamed from: g */
    public /* synthetic */ Object f377009g;

    /* renamed from: h */
    public final /* synthetic */ t f377010h;

    /* renamed from: i */
    public int f377011i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Continuation continuation) {
        super(continuation);
        this.f377010h = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f377009g = obj;
        this.f377011i |= Integer.MIN_VALUE;
        return this.f377010h.da(null, null, this);
    }
}
