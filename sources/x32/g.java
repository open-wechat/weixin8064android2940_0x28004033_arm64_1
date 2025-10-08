package x32;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f419808d;

    /* renamed from: e */
    public /* synthetic */ Object f419809e;

    /* renamed from: f */
    public final /* synthetic */ k f419810f;

    /* renamed from: g */
    public int f419811g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Continuation continuation) {
        super(continuation);
        this.f419810f = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419809e = obj;
        this.f419811g |= Integer.MIN_VALUE;
        return k.a(this.f419810f, 0, this);
    }
}
