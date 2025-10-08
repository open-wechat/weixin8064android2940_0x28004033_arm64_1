package h80;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f259767d;

    /* renamed from: e */
    public /* synthetic */ Object f259768e;

    /* renamed from: f */
    public final /* synthetic */ s f259769f;

    /* renamed from: g */
    public int f259770g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation continuation) {
        super(continuation);
        this.f259769f = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f259768e = obj;
        this.f259770g |= Integer.MIN_VALUE;
        return this.f259769f.da(0, this);
    }
}
