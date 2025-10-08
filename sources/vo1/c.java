package vo1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f385261d;

    /* renamed from: e */
    public /* synthetic */ Object f385262e;

    /* renamed from: f */
    public final /* synthetic */ d f385263f;

    /* renamed from: g */
    public int f385264g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f385263f = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f385262e = obj;
        this.f385264g |= Integer.MIN_VALUE;
        return this.f385263f.b(this);
    }
}
