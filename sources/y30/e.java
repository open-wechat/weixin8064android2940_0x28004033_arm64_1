package y30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f428865d;

    /* renamed from: e */
    public Object f428866e;

    /* renamed from: f */
    public Object f428867f;

    /* renamed from: g */
    public Object f428868g;

    /* renamed from: h */
    public Object f428869h;

    /* renamed from: i */
    public /* synthetic */ Object f428870i;

    /* renamed from: m */
    public final /* synthetic */ m f428871m;

    /* renamed from: n */
    public int f428872n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m mVar, Continuation continuation) {
        super(continuation);
        this.f428871m = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f428870i = obj;
        this.f428872n |= Integer.MIN_VALUE;
        return this.f428871m.L3(null, null, this);
    }
}
