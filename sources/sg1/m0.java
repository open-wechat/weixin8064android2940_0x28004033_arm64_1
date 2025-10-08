package sg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f355871d;

    /* renamed from: e, reason: collision with root package name */
    public Object f355872e;

    /* renamed from: f, reason: collision with root package name */
    public Object f355873f;

    /* renamed from: g, reason: collision with root package name */
    public Object f355874g;

    /* renamed from: h, reason: collision with root package name */
    public Object f355875h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f355876i;

    /* renamed from: m, reason: collision with root package name */
    public long f355877m;

    /* renamed from: n, reason: collision with root package name */
    public int f355878n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f355879o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f355880p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f355881q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ x0 f355882r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f355883s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(long j16, long j17, boolean z16, x0 x0Var, long j18, Continuation continuation) {
        super(2, continuation);
        this.f355879o = j16;
        this.f355880p = j17;
        this.f355881q = z16;
        this.f355882r = x0Var;
        this.f355883s = j18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f355879o, this.f355880p, this.f355881q, this.f355882r, this.f355883s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0212  */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0193 -> B:43:0x019c). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg1.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
