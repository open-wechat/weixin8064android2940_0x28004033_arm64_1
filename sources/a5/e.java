package a5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1027d;

    /* renamed from: e, reason: collision with root package name */
    public int f1028e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f1029f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1030g;

    /* renamed from: h, reason: collision with root package name */
    public Object f1031h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, Continuation continuation) {
        super(continuation);
        this.f1029f = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f1027d = obj;
        this.f1028e |= Integer.MIN_VALUE;
        return this.f1029f.f(null, this);
    }
}
