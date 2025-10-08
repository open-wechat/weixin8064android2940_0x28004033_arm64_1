package t64;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f361764d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f361765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f361766f;

    /* renamed from: g, reason: collision with root package name */
    public int f361767g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, Continuation continuation) {
        super(continuation);
        this.f361766f = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f361765e = obj;
        this.f361767g |= Integer.MIN_VALUE;
        return this.f361766f.c(this);
    }
}
