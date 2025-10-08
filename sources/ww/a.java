package ww;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f417640d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f417641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f417642f;

    /* renamed from: g, reason: collision with root package name */
    public int f417643g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar, Continuation continuation) {
        super(continuation);
        this.f417642f = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f417641e = obj;
        this.f417643g |= Integer.MIN_VALUE;
        return this.f417642f.Ca(null, null, this);
    }
}
