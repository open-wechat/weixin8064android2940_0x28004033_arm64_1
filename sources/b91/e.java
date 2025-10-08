package b91;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f13183d;

    /* renamed from: e */
    public Object f13184e;

    /* renamed from: f */
    public Object f13185f;

    /* renamed from: g */
    public /* synthetic */ Object f13186g;

    /* renamed from: h */
    public final /* synthetic */ f f13187h;

    /* renamed from: i */
    public int f13188i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Continuation continuation) {
        super(continuation);
        this.f13187h = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f13186g = obj;
        this.f13188i |= Integer.MIN_VALUE;
        return f.b(this.f13187h, null, this);
    }
}
