package fp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f232661d;

    /* renamed from: e, reason: collision with root package name */
    public Object f232662e;

    /* renamed from: f, reason: collision with root package name */
    public Object f232663f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f232664g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f232665h;

    /* renamed from: i, reason: collision with root package name */
    public int f232666i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, Continuation continuation) {
        super(continuation);
        this.f232665h = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f232664g = obj;
        this.f232666i |= Integer.MIN_VALUE;
        return u.I3(this.f232665h, null, this);
    }
}
