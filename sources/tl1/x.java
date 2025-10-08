package tl1;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x extends vh5.d {

    /* renamed from: d */
    public Object f365426d;

    /* renamed from: e */
    public Object f365427e;

    /* renamed from: f */
    public boolean f365428f;

    /* renamed from: g */
    public long f365429g;

    /* renamed from: h */
    public /* synthetic */ Object f365430h;

    /* renamed from: i */
    public final /* synthetic */ z f365431i;

    /* renamed from: m */
    public int f365432m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, Continuation continuation) {
        super(continuation);
        this.f365431i = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f365430h = obj;
        this.f365432m |= Integer.MIN_VALUE;
        return this.f365431i.a(this);
    }
}
