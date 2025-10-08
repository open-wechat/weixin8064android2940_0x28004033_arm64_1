package kc2;

import kotlin.coroutines.Continuation;
import vh5.d;

/* loaded from: classes12.dex */
public final class a extends d {

    /* renamed from: d */
    public Object f288368d;

    /* renamed from: e */
    public Object f288369e;

    /* renamed from: f */
    public Object f288370f;

    /* renamed from: g */
    public /* synthetic */ Object f288371g;

    /* renamed from: h */
    public final /* synthetic */ c f288372h;

    /* renamed from: i */
    public int f288373i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(continuation);
        this.f288372h = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f288371g = obj;
        this.f288373i |= Integer.MIN_VALUE;
        return this.f288372h.a(null, this);
    }
}
