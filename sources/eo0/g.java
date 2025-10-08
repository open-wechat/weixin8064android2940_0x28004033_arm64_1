package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g extends vh5.d {

    /* renamed from: d */
    public Object f222382d;

    /* renamed from: e */
    public Object f222383e;

    /* renamed from: f */
    public /* synthetic */ Object f222384f;

    /* renamed from: g */
    public final /* synthetic */ j f222385g;

    /* renamed from: h */
    public int f222386h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, Continuation continuation) {
        super(continuation);
        this.f222385g = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222384f = obj;
        this.f222386h |= Integer.MIN_VALUE;
        return this.f222385g.a(null, this);
    }
}
