package c1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f18984d;

    /* renamed from: e */
    public Object f18985e;

    /* renamed from: f */
    public int f18986f;

    /* renamed from: g */
    public int f18987g;

    /* renamed from: h */
    public /* synthetic */ Object f18988h;

    /* renamed from: i */
    public final /* synthetic */ h f18989i;

    /* renamed from: m */
    public int f18990m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f18989i = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f18988h = obj;
        this.f18990m |= Integer.MIN_VALUE;
        return this.f18989i.a(null, this);
    }
}
