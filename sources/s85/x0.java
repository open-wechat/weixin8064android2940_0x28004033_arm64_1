package s85;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class x0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f354016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f354017e;

    /* renamed from: f, reason: collision with root package name */
    public int f354018f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(s1 s1Var, Continuation continuation) {
        super(continuation);
        this.f354017e = s1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f354016d = obj;
        this.f354018f |= Integer.MIN_VALUE;
        return s1.b(this.f354017e, this);
    }
}
