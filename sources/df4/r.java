package df4;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f211042d;

    /* renamed from: e */
    public /* synthetic */ Object f211043e;

    /* renamed from: f */
    public final /* synthetic */ s f211044f;

    /* renamed from: g */
    public int f211045g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation continuation) {
        super(continuation);
        this.f211044f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f211043e = obj;
        this.f211045g |= Integer.MIN_VALUE;
        return this.f211044f.A3(null, this);
    }
}
