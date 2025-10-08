package ki2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f289904d;

    /* renamed from: e, reason: collision with root package name */
    public Object f289905e;

    /* renamed from: f, reason: collision with root package name */
    public Object f289906f;

    /* renamed from: g, reason: collision with root package name */
    public int f289907g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f289908h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f289909i;

    /* renamed from: m, reason: collision with root package name */
    public int f289910m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Continuation continuation) {
        super(continuation);
        this.f289909i = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f289908h = obj;
        this.f289910m |= Integer.MIN_VALUE;
        return this.f289909i.c(null, null, 0, this);
    }
}
