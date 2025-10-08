package jp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f281889d;

    /* renamed from: e */
    public Object f281890e;

    /* renamed from: f */
    public Object f281891f;

    /* renamed from: g */
    public Object f281892g;

    /* renamed from: h */
    public Object f281893h;

    /* renamed from: i */
    public Object f281894i;

    /* renamed from: m */
    public /* synthetic */ Object f281895m;

    /* renamed from: n */
    public final /* synthetic */ s f281896n;

    /* renamed from: o */
    public int f281897o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation continuation) {
        super(continuation);
        this.f281896n = sVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f281895m = obj;
        this.f281897o |= Integer.MIN_VALUE;
        return this.f281896n.i(null, null, this);
    }
}
