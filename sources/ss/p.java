package ss;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f358487d;

    /* renamed from: e */
    public Object f358488e;

    /* renamed from: f */
    public Object f358489f;

    /* renamed from: g */
    public Object f358490g;

    /* renamed from: h */
    public Object f358491h;

    /* renamed from: i */
    public /* synthetic */ Object f358492i;

    /* renamed from: m */
    public final /* synthetic */ r f358493m;

    /* renamed from: n */
    public int f358494n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, Continuation continuation) {
        super(continuation);
        this.f358493m = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f358492i = obj;
        this.f358494n |= Integer.MIN_VALUE;
        return this.f358493m.s(null, null, 0, this);
    }
}
