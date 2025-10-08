package mn1;

import kotlin.coroutines.Continuation;
import vh5.d;

/* loaded from: classes7.dex */
public final class a extends d {

    /* renamed from: d, reason: collision with root package name */
    public Object f305945d;

    /* renamed from: e, reason: collision with root package name */
    public Object f305946e;

    /* renamed from: f, reason: collision with root package name */
    public Object f305947f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f305948g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f305949h;

    /* renamed from: i, reason: collision with root package name */
    public int f305950i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f305949h = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f305948g = obj;
        this.f305950i |= Integer.MIN_VALUE;
        return this.f305949h.i(null, null, this);
    }
}
