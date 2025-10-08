package kp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v extends vh5.d {

    /* renamed from: d */
    public Object f293454d;

    /* renamed from: e */
    public Object f293455e;

    /* renamed from: f */
    public /* synthetic */ Object f293456f;

    /* renamed from: g */
    public final /* synthetic */ y f293457g;

    /* renamed from: h */
    public int f293458h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, Continuation continuation) {
        super(continuation);
        this.f293457g = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293456f = obj;
        this.f293458h |= Integer.MIN_VALUE;
        return this.f293457g.d(null, null, this);
    }
}
