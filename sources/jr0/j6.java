package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282656d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f282657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282658f;

    /* renamed from: g, reason: collision with root package name */
    public int f282659g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282658f = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282657e = obj;
        this.f282659g |= Integer.MIN_VALUE;
        return this.f282658f.m0(null, this);
    }
}
