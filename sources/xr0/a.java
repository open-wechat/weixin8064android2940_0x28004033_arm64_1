package xr0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f427194d;

    /* renamed from: e */
    public /* synthetic */ Object f427195e;

    /* renamed from: f */
    public final /* synthetic */ e f427196f;

    /* renamed from: g */
    public int f427197g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, Continuation continuation) {
        super(continuation);
        this.f427196f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f427195e = obj;
        this.f427197g |= Integer.MIN_VALUE;
        Object objE = this.f427196f.e(null, null, this);
        return objE == uh5.a.f373049d ? objE : Result.m310boximpl(objE);
    }
}
