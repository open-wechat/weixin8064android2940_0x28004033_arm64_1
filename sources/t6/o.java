package t6;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o extends vh5.d {

    /* renamed from: d */
    public Object f361710d;

    /* renamed from: e */
    public Object f361711e;

    /* renamed from: f */
    public Object f361712f;

    /* renamed from: g */
    public /* synthetic */ Object f361713g;

    /* renamed from: h */
    public final /* synthetic */ q f361714h;

    /* renamed from: i */
    public int f361715i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Continuation continuation) {
        super(continuation);
        this.f361714h = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f361713g = obj;
        this.f361715i |= Integer.MIN_VALUE;
        return this.f361714h.b(null, this);
    }
}
