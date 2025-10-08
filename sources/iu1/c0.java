package iu1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f272462d;

    /* renamed from: e, reason: collision with root package name */
    public int f272463e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f272464f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f272464f = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272462d = obj;
        this.f272463e |= Integer.MIN_VALUE;
        return this.f272464f.emit(null, this);
    }
}
