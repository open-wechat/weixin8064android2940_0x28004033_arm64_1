package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f292984d;

    /* renamed from: e, reason: collision with root package name */
    public int f292985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f292986f;

    /* renamed from: g, reason: collision with root package name */
    public Object f292987g;

    /* renamed from: h, reason: collision with root package name */
    public Object f292988h;

    /* renamed from: i, reason: collision with root package name */
    public int f292989i;

    /* renamed from: m, reason: collision with root package name */
    public int f292990m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Continuation continuation) {
        super(continuation);
        this.f292986f = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292984d = obj;
        this.f292985e |= Integer.MIN_VALUE;
        return this.f292986f.a(null, this);
    }
}
