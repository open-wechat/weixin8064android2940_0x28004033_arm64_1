package x30;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f419730d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419731e;

    /* renamed from: f, reason: collision with root package name */
    public Object f419732f;

    /* renamed from: g, reason: collision with root package name */
    public Object f419733g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f419734h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f419735i;

    /* renamed from: m, reason: collision with root package name */
    public int f419736m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, Continuation continuation) {
        super(continuation);
        this.f419735i = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f419734h = obj;
        this.f419736m |= Integer.MIN_VALUE;
        return r.J3(this.f419735i, null, null, this);
    }
}
