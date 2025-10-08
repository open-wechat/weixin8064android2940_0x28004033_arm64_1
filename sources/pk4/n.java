package pk4;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f328044d;

    /* renamed from: e */
    public Object f328045e;

    /* renamed from: f */
    public int f328046f;

    /* renamed from: g */
    public /* synthetic */ Object f328047g;

    /* renamed from: h */
    public final /* synthetic */ p f328048h;

    /* renamed from: i */
    public int f328049i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Continuation continuation) {
        super(continuation);
        this.f328048h = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f328047g = obj;
        this.f328049i |= Integer.MIN_VALUE;
        return this.f328048h.c(this);
    }
}
