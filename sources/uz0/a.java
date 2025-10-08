package uz0;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f376956d;

    /* renamed from: e */
    public final /* synthetic */ b f376957e;

    /* renamed from: f */
    public int f376958f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f376957e = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f376956d = obj;
        this.f376958f |= Integer.MIN_VALUE;
        return this.f376957e.a(null, null, this);
    }
}
