package g02;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f234664d;

    /* renamed from: e */
    public Object f234665e;

    /* renamed from: f */
    public Object f234666f;

    /* renamed from: g */
    public Object f234667g;

    /* renamed from: h */
    public /* synthetic */ Object f234668h;

    /* renamed from: i */
    public final /* synthetic */ y f234669i;

    /* renamed from: m */
    public int f234670m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(y yVar, Continuation continuation) {
        super(continuation);
        this.f234669i = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f234668h = obj;
        this.f234670m |= Integer.MIN_VALUE;
        return y.P3(this.f234669i, null, null, this);
    }
}
