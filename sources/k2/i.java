package k2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f285729d;

    /* renamed from: e */
    public long f285730e;

    /* renamed from: f */
    public long f285731f;

    /* renamed from: g */
    public /* synthetic */ Object f285732g;

    /* renamed from: h */
    public final /* synthetic */ k f285733h;

    /* renamed from: i */
    public int f285734i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(continuation);
        this.f285733h = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f285732g = obj;
        this.f285734i |= Integer.MIN_VALUE;
        return this.f285733h.a(0L, 0L, this);
    }
}
