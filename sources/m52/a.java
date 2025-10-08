package m52;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f302666d;

    /* renamed from: e */
    public Object f302667e;

    /* renamed from: f */
    public Object f302668f;

    /* renamed from: g */
    public boolean f302669g;

    /* renamed from: h */
    public /* synthetic */ Object f302670h;

    /* renamed from: i */
    public final /* synthetic */ i f302671i;

    /* renamed from: m */
    public int f302672m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i iVar, Continuation continuation) {
        super(continuation);
        this.f302671i = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f302670h = obj;
        this.f302672m |= Integer.MIN_VALUE;
        return this.f302671i.a(null, null, false, this);
    }
}
