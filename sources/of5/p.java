package of5;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f319403d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f319404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f319405f;

    /* renamed from: g, reason: collision with root package name */
    public int f319406g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, Continuation continuation) {
        super(continuation);
        this.f319405f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319404e = obj;
        this.f319406g |= Integer.MIN_VALUE;
        return s.b(this.f319405f, null, this);
    }
}
