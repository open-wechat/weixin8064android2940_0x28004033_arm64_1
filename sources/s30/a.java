package s30;

import kotlin.coroutines.Continuation;
import vh5.d;

/* loaded from: classes7.dex */
public final class a extends d {

    /* renamed from: d */
    public Object f351667d;

    /* renamed from: e */
    public Object f351668e;

    /* renamed from: f */
    public int f351669f;

    /* renamed from: g */
    public /* synthetic */ Object f351670g;

    /* renamed from: h */
    public final /* synthetic */ b f351671h;

    /* renamed from: i */
    public int f351672i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f351671h = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f351670g = obj;
        this.f351672i |= Integer.MIN_VALUE;
        return this.f351671h.I3(null, this);
    }
}
