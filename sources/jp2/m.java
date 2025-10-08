package jp2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f281728d;

    /* renamed from: e */
    public Object f281729e;

    /* renamed from: f */
    public Object f281730f;

    /* renamed from: g */
    public Object f281731g;

    /* renamed from: h */
    public Object f281732h;

    /* renamed from: i */
    public int f281733i;

    /* renamed from: m */
    public /* synthetic */ Object f281734m;

    /* renamed from: n */
    public final /* synthetic */ o f281735n;

    /* renamed from: o */
    public int f281736o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Continuation continuation) {
        super(continuation);
        this.f281735n = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f281734m = obj;
        this.f281736o |= Integer.MIN_VALUE;
        return this.f281735n.b(null, 0, this);
    }
}
