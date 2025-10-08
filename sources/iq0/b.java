package iq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f271913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f271914e;

    /* renamed from: f, reason: collision with root package name */
    public int f271915f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(r rVar, Continuation continuation) {
        super(continuation);
        this.f271914e = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f271913d = obj;
        this.f271915f |= Integer.MIN_VALUE;
        return this.f271914e.i(0, this);
    }
}
