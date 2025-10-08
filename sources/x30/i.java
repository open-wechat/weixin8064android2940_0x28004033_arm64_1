package x30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f419714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f419715e;

    /* renamed from: f, reason: collision with root package name */
    public int f419716f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar, Continuation continuation) {
        super(continuation);
        this.f419715e = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419714d = obj;
        this.f419716f |= Integer.MIN_VALUE;
        return this.f419715e.L3(null, null, this);
    }
}
