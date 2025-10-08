package ir0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f272097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f272098e;

    /* renamed from: f, reason: collision with root package name */
    public int f272099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, Continuation continuation) {
        super(continuation);
        this.f272098e = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f272097d = obj;
        this.f272099f |= Integer.MIN_VALUE;
        return this.f272098e.b(false, this);
    }
}
