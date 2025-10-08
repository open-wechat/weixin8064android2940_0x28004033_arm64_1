package s85;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f353978d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f353979e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f353980f;

    /* renamed from: g, reason: collision with root package name */
    public int f353981g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(s1 s1Var, Continuation continuation) {
        super(continuation);
        this.f353980f = s1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f353979e = obj;
        this.f353981g |= Integer.MIN_VALUE;
        return this.f353980f.O3(this);
    }
}
