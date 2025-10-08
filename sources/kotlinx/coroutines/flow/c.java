package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f292862d;

    /* renamed from: e */
    public /* synthetic */ Object f292863e;

    /* renamed from: f */
    public final /* synthetic */ d f292864f;

    /* renamed from: g */
    public int f292865g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f292864f = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292863e = obj;
        this.f292865g |= Integer.MIN_VALUE;
        return this.f292864f.f(null, this);
    }
}
