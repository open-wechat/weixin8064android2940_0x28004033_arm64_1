package sc2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f354745d;

    /* renamed from: e */
    public Object f354746e;

    /* renamed from: f */
    public int f354747f;

    /* renamed from: g */
    public /* synthetic */ Object f354748g;

    /* renamed from: h */
    public final /* synthetic */ e f354749h;

    /* renamed from: i */
    public int f354750i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, Continuation continuation) {
        super(continuation);
        this.f354749h = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f354748g = obj;
        this.f354750i |= Integer.MIN_VALUE;
        return e.a(this.f354749h, 0, this);
    }
}
