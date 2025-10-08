package e52;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f218670d;

    /* renamed from: e */
    public /* synthetic */ Object f218671e;

    /* renamed from: f */
    public final /* synthetic */ g f218672f;

    /* renamed from: g */
    public int f218673g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f218672f = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f218671e = obj;
        this.f218673g |= Integer.MIN_VALUE;
        return this.f218672f.a(this);
    }
}
