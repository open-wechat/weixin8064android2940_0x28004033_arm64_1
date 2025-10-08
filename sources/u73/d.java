package u73;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f370761d;

    /* renamed from: e */
    public /* synthetic */ Object f370762e;

    /* renamed from: f */
    public final /* synthetic */ f f370763f;

    /* renamed from: g */
    public int f370764g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Continuation continuation) {
        super(continuation);
        this.f370763f = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f370762e = obj;
        this.f370764g |= Integer.MIN_VALUE;
        return this.f370763f.a(this);
    }
}
