package ww;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f417687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f417688e;

    /* renamed from: f, reason: collision with root package name */
    public int f417689f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation continuation) {
        super(continuation);
        this.f417688e = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f417687d = obj;
        this.f417689f |= Integer.MIN_VALUE;
        return this.f417688e.Ma(null, this);
    }
}
