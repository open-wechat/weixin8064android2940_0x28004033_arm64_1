package tc2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f363588d;

    /* renamed from: e */
    public /* synthetic */ Object f363589e;

    /* renamed from: f */
    public final /* synthetic */ e f363590f;

    /* renamed from: g */
    public int f363591g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Continuation continuation) {
        super(continuation);
        this.f363590f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f363589e = obj;
        this.f363591g |= Integer.MIN_VALUE;
        return this.f363590f.m(this);
    }
}
