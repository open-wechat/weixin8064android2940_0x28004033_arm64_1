package v61;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f379269d;

    /* renamed from: e, reason: collision with root package name */
    public Object f379270e;

    /* renamed from: f, reason: collision with root package name */
    public Object f379271f;

    /* renamed from: g, reason: collision with root package name */
    public Object f379272g;

    /* renamed from: h, reason: collision with root package name */
    public int f379273h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f379274i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f379275m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f379276n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ s f379277o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f379278p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ f0 f379279q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ f0 f379280r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ f0 f379281s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ f0 f379282t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f379283u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(com.tencent.mm.plugin.appbrand.y yVar, boolean z16, int i16, s sVar, boolean z17, f0 f0Var, f0 f0Var2, f0 f0Var3, f0 f0Var4, int i17, Continuation continuation) {
        super(2, continuation);
        this.f379274i = yVar;
        this.f379275m = z16;
        this.f379276n = i16;
        this.f379277o = sVar;
        this.f379278p = z17;
        this.f379279q = f0Var;
        this.f379280r = f0Var2;
        this.f379281s = f0Var3;
        this.f379282t = f0Var4;
        this.f379283u = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f379274i, this.f379275m, this.f379276n, this.f379277o, this.f379278p, this.f379279q, this.f379280r, this.f379281s, this.f379282t, this.f379283u, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v61.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
