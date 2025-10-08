package vj2;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f383401d;

    /* renamed from: e */
    public Object f383402e;

    /* renamed from: f */
    public boolean f383403f;

    /* renamed from: g */
    public /* synthetic */ Object f383404g;

    /* renamed from: h */
    public final /* synthetic */ u f383405h;

    /* renamed from: i */
    public int f383406i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(u uVar, Continuation continuation) {
        super(continuation);
        this.f383405h = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f383404g = obj;
        this.f383406i |= Integer.MIN_VALUE;
        return this.f383405h.e(null, false, this);
    }
}
