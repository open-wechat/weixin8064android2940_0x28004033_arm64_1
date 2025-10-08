package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267760d;

    /* renamed from: e, reason: collision with root package name */
    public int f267761e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f267762f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f267763g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f267764h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f267765i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f267766m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f267767n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(r0 r0Var, String str, boolean z16, boolean z17, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267763g = r0Var;
        this.f267764h = str;
        this.f267765i = z16;
        this.f267766m = z17;
        this.f267767n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h0 h0Var = new h0(this.f267763g, this.f267764h, this.f267765i, this.f267766m, this.f267767n, continuation);
        h0Var.f267762f = obj;
        return h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0287  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
