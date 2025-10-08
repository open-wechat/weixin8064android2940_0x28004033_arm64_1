package sc2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f354751d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f354752e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f354753f;

    /* renamed from: g, reason: collision with root package name */
    public int f354754g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Continuation continuation) {
        super(continuation);
        this.f354753f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f354752e = obj;
        this.f354754g |= Integer.MIN_VALUE;
        return this.f354753f.b(this);
    }
}
