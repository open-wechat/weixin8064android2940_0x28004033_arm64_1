package r6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f342717d;

    /* renamed from: e */
    public Object f342718e;

    /* renamed from: f */
    public /* synthetic */ Object f342719f;

    /* renamed from: g */
    public final /* synthetic */ g f342720g;

    /* renamed from: h */
    public int f342721h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f342720g = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f342719f = obj;
        this.f342721h |= Integer.MIN_VALUE;
        return this.f342720g.b(null, this);
    }
}
