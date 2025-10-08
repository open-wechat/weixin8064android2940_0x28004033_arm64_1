package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282879d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282880e;

    /* renamed from: f, reason: collision with root package name */
    public int f282881f;

    /* renamed from: g, reason: collision with root package name */
    public int f282882g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f282883h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z7 f282884i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Continuation f282885m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f282886n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f282887o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(z7 z7Var, Continuation continuation, boolean z16, String str, Continuation continuation2) {
        super(2, continuation2);
        this.f282884i = z7Var;
        this.f282885m = continuation;
        this.f282886n = z16;
        this.f282887o = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r7 r7Var = new r7(this.f282884i, this.f282885m, this.f282886n, this.f282887o, continuation);
        r7Var.f282883h = obj;
        return r7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0221  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.r7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
