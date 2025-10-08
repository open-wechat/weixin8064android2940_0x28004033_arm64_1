package w72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f389530d;

    /* renamed from: e */
    public Object f389531e;

    /* renamed from: f */
    public /* synthetic */ Object f389532f;

    /* renamed from: g */
    public final /* synthetic */ m f389533g;

    /* renamed from: h */
    public int f389534h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m mVar, Continuation continuation) {
        super(continuation);
        this.f389533g = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389532f = obj;
        this.f389534h |= Integer.MIN_VALUE;
        return this.f389533g.a(null, this);
    }
}
