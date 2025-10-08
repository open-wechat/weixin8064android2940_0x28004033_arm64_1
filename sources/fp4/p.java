package fp4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f232656d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f232657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f232658f;

    /* renamed from: g, reason: collision with root package name */
    public int f232659g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, Continuation continuation) {
        super(continuation);
        this.f232658f = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f232657e = obj;
        this.f232659g |= Integer.MIN_VALUE;
        return this.f232658f.P3(null, this);
    }
}
