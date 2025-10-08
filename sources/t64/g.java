package t64;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f361769d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f361770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f361771f;

    /* renamed from: g, reason: collision with root package name */
    public int f361772g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Continuation continuation) {
        super(continuation);
        this.f361771f = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f361770e = obj;
        this.f361772g |= Integer.MIN_VALUE;
        return this.f361771f.d(this);
    }
}
