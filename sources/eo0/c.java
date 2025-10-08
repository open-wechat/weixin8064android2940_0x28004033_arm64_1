package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f222364d;

    /* renamed from: e */
    public Object f222365e;

    /* renamed from: f */
    public Object f222366f;

    /* renamed from: g */
    public Object f222367g;

    /* renamed from: h */
    public /* synthetic */ Object f222368h;

    /* renamed from: i */
    public final /* synthetic */ j f222369i;

    /* renamed from: m */
    public int f222370m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar, Continuation continuation) {
        super(continuation);
        this.f222369i = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222368h = obj;
        this.f222370m |= Integer.MIN_VALUE;
        return this.f222369i.b(null, null, this);
    }
}
