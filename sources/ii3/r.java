package ii3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f270404d;

    /* renamed from: e */
    public int f270405e;

    /* renamed from: f */
    public int f270406f;

    /* renamed from: g */
    public /* synthetic */ Object f270407g;

    /* renamed from: h */
    public final /* synthetic */ s f270408h;

    /* renamed from: i */
    public int f270409i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation continuation) {
        super(continuation);
        this.f270408h = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f270407g = obj;
        this.f270409i |= Integer.MIN_VALUE;
        return this.f270408h.a(null, 0, 0, this);
    }
}
