package x32;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f419803d;

    /* renamed from: e */
    public final /* synthetic */ k f419804e;

    /* renamed from: f */
    public int f419805f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, Continuation continuation) {
        super(continuation);
        this.f419804e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419803d = obj;
        this.f419805f |= Integer.MIN_VALUE;
        return this.f419804e.c(this);
    }
}
