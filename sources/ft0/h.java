package ft0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f233322d;

    /* renamed from: e */
    public Object f233323e;

    /* renamed from: f */
    public Object f233324f;

    /* renamed from: g */
    public Object f233325g;

    /* renamed from: h */
    public Object f233326h;

    /* renamed from: i */
    public int f233327i;

    /* renamed from: m */
    public /* synthetic */ Object f233328m;

    /* renamed from: n */
    public final /* synthetic */ n f233329n;

    /* renamed from: o */
    public int f233330o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, Continuation continuation) {
        super(continuation);
        this.f233329n = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f233328m = obj;
        this.f233330o |= Integer.MIN_VALUE;
        return this.f233329n.d(null, null, 0, 0.0f, false, this);
    }
}
