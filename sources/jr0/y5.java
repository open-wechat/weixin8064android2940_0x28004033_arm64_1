package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f283054f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f283055g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f283056h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Continuation f283057i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(z7 z7Var, boolean z16, boolean z17, boolean z18, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f283053e = z7Var;
        this.f283054f = z16;
        this.f283055g = z17;
        this.f283056h = z18;
        this.f283057i = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y5(this.f283053e, this.f283054f, this.f283055g, this.f283056h, this.f283057i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.y5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
