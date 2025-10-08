package w72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f389523d;

    /* renamed from: e */
    public /* synthetic */ Object f389524e;

    /* renamed from: f */
    public final /* synthetic */ b f389525f;

    /* renamed from: g */
    public int f389526g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f389525f = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f389524e = obj;
        this.f389526g |= Integer.MIN_VALUE;
        return this.f389525f.b(this);
    }
}
