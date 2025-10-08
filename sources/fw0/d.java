package fw0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f233905d;

    /* renamed from: e */
    public /* synthetic */ Object f233906e;

    /* renamed from: f */
    public final /* synthetic */ e f233907f;

    /* renamed from: g */
    public int f233908g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.f233907f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f233906e = obj;
        this.f233908g |= Integer.MIN_VALUE;
        return this.f233907f.b(this);
    }
}
