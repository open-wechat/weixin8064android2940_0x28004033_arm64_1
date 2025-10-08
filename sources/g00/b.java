package g00;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f234482d;

    /* renamed from: e, reason: collision with root package name */
    public Object f234483e;

    /* renamed from: f, reason: collision with root package name */
    public Object f234484f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f234485g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f234486h;

    /* renamed from: i, reason: collision with root package name */
    public int f234487i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, Continuation continuation) {
        super(continuation);
        this.f234486h = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f234485g = obj;
        this.f234487i |= Integer.MIN_VALUE;
        return this.f234486h.e(null, null, null, this);
    }
}
