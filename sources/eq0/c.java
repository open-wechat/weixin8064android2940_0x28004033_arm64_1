package eq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f223072d;

    /* renamed from: e */
    public Object f223073e;

    /* renamed from: f */
    public /* synthetic */ Object f223074f;

    /* renamed from: g */
    public final /* synthetic */ i f223075g;

    /* renamed from: h */
    public int f223076h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, Continuation continuation) {
        super(continuation);
        this.f223075g = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f223074f = obj;
        this.f223076h |= Integer.MIN_VALUE;
        return this.f223075g.c(null, null, null, this);
    }
}
