package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f282756d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282757e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282758f;

    /* renamed from: g, reason: collision with root package name */
    public Object f282759g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f282760h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z7 f282761i;

    /* renamed from: m, reason: collision with root package name */
    public int f282762m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(z7 z7Var, Continuation continuation) {
        super(continuation);
        this.f282761i = z7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f282760h = obj;
        this.f282762m |= Integer.MIN_VALUE;
        return z7.i(this.f282761i, this);
    }
}
