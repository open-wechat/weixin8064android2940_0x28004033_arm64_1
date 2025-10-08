package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vn extends vh5.d {

    /* renamed from: d */
    public Object f432007d;

    /* renamed from: e */
    public Object f432008e;

    /* renamed from: f */
    public Object f432009f;

    /* renamed from: g */
    public /* synthetic */ Object f432010g;

    /* renamed from: h */
    public final /* synthetic */ zn f432011h;

    /* renamed from: i */
    public int f432012i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn(zn znVar, Continuation continuation) {
        super(continuation);
        this.f432011h = znVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f432010g = obj;
        this.f432012i |= Integer.MIN_VALUE;
        return zn.N3(this.f432011h, this);
    }
}
