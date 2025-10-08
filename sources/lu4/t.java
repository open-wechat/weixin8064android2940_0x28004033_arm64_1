package lu4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t extends vh5.d {

    /* renamed from: d */
    public Object f300804d;

    /* renamed from: e */
    public Object f300805e;

    /* renamed from: f */
    public /* synthetic */ Object f300806f;

    /* renamed from: g */
    public final /* synthetic */ u f300807g;

    /* renamed from: h */
    public int f300808h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Continuation continuation) {
        super(continuation);
        this.f300807g = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f300806f = obj;
        this.f300808h |= Integer.MIN_VALUE;
        return this.f300807g.b(null, null, null, null, this);
    }
}
