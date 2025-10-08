package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f238022d;

    /* renamed from: e */
    public Object f238023e;

    /* renamed from: f */
    public Object f238024f;

    /* renamed from: g */
    public boolean f238025g;

    /* renamed from: h */
    public /* synthetic */ Object f238026h;

    /* renamed from: i */
    public final /* synthetic */ q f238027i;

    /* renamed from: m */
    public int f238028m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, Continuation continuation) {
        super(continuation);
        this.f238027i = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f238026h = obj;
        this.f238028m |= Integer.MIN_VALUE;
        return this.f238027i.a(null, this);
    }
}
