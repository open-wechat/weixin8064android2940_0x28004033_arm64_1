package of5;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f319384d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f319385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f319386f;

    /* renamed from: g, reason: collision with root package name */
    public int f319387g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(s sVar, Continuation continuation) {
        super(continuation);
        this.f319386f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f319385e = obj;
        this.f319387g |= Integer.MIN_VALUE;
        return this.f319386f.d(null, this);
    }
}
