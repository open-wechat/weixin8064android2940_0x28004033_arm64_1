package j52;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f276978d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f276979e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s3 f276980f;

    /* renamed from: g, reason: collision with root package name */
    public int f276981g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(s3 s3Var, Continuation continuation) {
        super(continuation);
        this.f276980f = s3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f276979e = obj;
        this.f276981g |= Integer.MIN_VALUE;
        return s3.C3(this.f276980f, null, this);
    }
}
