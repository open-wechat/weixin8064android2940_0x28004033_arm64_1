package of5;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f319400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f319401e;

    /* renamed from: f, reason: collision with root package name */
    public int f319402f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, Continuation continuation) {
        super(continuation);
        this.f319401e = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319400d = obj;
        this.f319402f |= Integer.MIN_VALUE;
        return s.a(this.f319401e, null, this);
    }
}
