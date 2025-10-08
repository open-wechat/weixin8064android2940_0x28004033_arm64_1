package cd0;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f22947d;

    /* renamed from: e */
    public final /* synthetic */ g f22948e;

    /* renamed from: f */
    public int f22949f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f22948e = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f22947d = obj;
        this.f22949f |= Integer.MIN_VALUE;
        return this.f22948e.a(null, null, null, null, this);
    }
}
